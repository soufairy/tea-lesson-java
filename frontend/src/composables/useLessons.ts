import { ref, watch } from "vue";
import { fetchLessons, type Lesson } from "../api/lessons";

/** レッスン一覧の「状態」。値が変わると、使っている画面が自動で描き直される。 */
export function useLessons() {
  const lessons = ref<Lesson[]>([]);
  const availableOnly = ref(false);
  const loading = ref(false);
  const failed = ref(false);
  let latest = 0;

  async function load() {
    const turn = ++latest;
    loading.value = true;
    failed.value = false;
    try {
      const result = await fetchLessons(availableOnly.value);
      if (turn === latest) lessons.value = result; // 続けて切り替えたとき、遅れて届いた古い返事は使わない
    } catch (error) {
      console.error(error);
      if (turn === latest) failed.value = true;
    } finally {
      if (turn === latest) loading.value = false;
    }
  }

  // 「空きのある日だけ」を切り替えるたびに読み直す。immediate は、開いた直後にも1回動かす印
  watch(availableOnly, load, { immediate: true });

  return { lessons, availableOnly, loading, failed, load };
}
