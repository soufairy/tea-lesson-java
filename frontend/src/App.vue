<script setup lang="ts">
import LessonCard from "./components/LessonCard.vue";
import { useLessons } from "./composables/useLessons";

const { lessons, availableOnly, loading, failed, load } = useLessons();
</script>

<template>
  <main>
    <h1>レッスン一覧</h1>
    <p class="lead">学習用の画面です。データはすべて見本です。</p>

    <label class="filter">
      <input v-model="availableOnly" type="checkbox" />
      空きのある日だけ
    </label>

    <div v-if="failed" class="notice" role="alert">
      <p>レッスンを読み込めませんでした。Javaが動いているか確かめてください。</p>
      <button type="button" @click="load">もう一度読み込む</button>
    </div>
    <p v-else-if="loading && !lessons.length" class="notice">読み込み中…</p>
    <p v-else-if="!lessons.length" class="notice">いま募集しているレッスンはありません。</p>
    <ul v-else class="list" :aria-busy="loading">
      <LessonCard v-for="lesson in lessons" :key="lesson.id" :lesson="lesson" />
    </ul>
  </main>
</template>
