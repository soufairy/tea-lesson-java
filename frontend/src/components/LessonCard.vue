<script setup lang="ts">
import { computed } from "vue";
import type { Lesson } from "../api/lessons";

// 親（App.vue）から、レッスンを1件受け取る
const props = defineProps<{ lesson: Lesson }>();

const dateLabel = computed(() => {
  const [year, month, day] = props.lesson.lessonDate.split("-").map(Number);
  const week = "日月火水木金土"[new Date(year!, month! - 1, day).getDay()];
  return `${month}月${day}日（${week}）`;
});

const statusLabel = computed(() => {
  switch (props.lesson.status) {
    case "OPEN":
      return "募集中";
    case "EXTRA":
      return `追加募集・残席${props.lesson.seatsLeft}名`;
    case "FULL":
      return "満席";
  }
});
</script>

<template>
  <li class="card" :class="{ full: lesson.status === 'FULL' }">
    <div class="head">
      <strong class="date">{{ dateLabel }}</strong>
      <span class="status" :class="lesson.status.toLowerCase()">{{ statusLabel }}</span>
    </div>
    <p class="theme">{{ lesson.themeName }}</p>
    <p class="detail">
      {{ lesson.startTime }}〜{{ lesson.endTime }}・{{ lesson.fee.toLocaleString() }}円・定員{{ lesson.capacity }}名
    </p>
  </li>
</template>
