import { flushPromises, mount } from "@vue/test-utils";
import { afterEach, expect, test, vi } from "vitest";
import App from "./App.vue";
import type { Lesson } from "./api/lessons";

const base = { startTime: "11:30", endTime: "14:30", fee: 5000, capacity: 6, seatsLeft: null };
const lessons: Lesson[] = [
  { ...base, id: 1, themeName: "はじめての紅茶", lessonDate: "2027-01-16", status: "OPEN" },
  { ...base, id: 2, themeName: "はじめての紅茶", lessonDate: "2027-02-08", status: "FULL" },
  { ...base, id: 3, themeName: "季節のお茶会", lessonDate: "2027-02-20", status: "EXTRA", seatsLeft: 1 },
];
const reply = (body: unknown, status = 200) => new Response(JSON.stringify(body), { status });

afterEach(() => vi.unstubAllGlobals());

test("日付と、募集の状態を日本語で出す", async () => {
  vi.stubGlobal("fetch", vi.fn(async () => reply(lessons)));
  const wrapper = mount(App);
  await flushPromises();
  const cards = wrapper.findAll(".card").map((card) => card.text());
  expect(cards).toHaveLength(3);
  expect(cards[0]).toContain("1月16日（土）");
  expect(cards[0]).toContain("募集中");
  expect(cards[0]).toContain("11:30〜14:30・5,000円・定員6名");
  expect(cards[1]).toContain("満席");
  expect(cards[2]).toContain("追加募集・残席1名");
});

test("「空きのある日だけ」を押すと、条件を付けて読み直す", async () => {
  const fetchMock = vi.fn(async (url: string) => reply(url.includes("availableOnly=true") ? [lessons[0]] : lessons));
  vi.stubGlobal("fetch", fetchMock);
  const wrapper = mount(App);
  await flushPromises();
  await wrapper.get("input[type=checkbox]").setValue(true);
  await flushPromises();
  expect(fetchMock).toHaveBeenLastCalledWith("/api/lessons?availableOnly=true");
  expect(wrapper.findAll(".card")).toHaveLength(1);
});

test("読み込めないときは知らせて、もう一度試せる", async () => {
  vi.spyOn(console, "error").mockImplementation(() => {});
  let ok = false;
  vi.stubGlobal("fetch", vi.fn(async () => (ok ? reply(lessons) : reply({}, 500))));
  const wrapper = mount(App);
  await flushPromises();
  expect(wrapper.get("[role=alert]").text()).toContain("読み込めませんでした");
  ok = true;
  await wrapper.get("button").trigger("click");
  await flushPromises();
  expect(wrapper.findAll(".card")).toHaveLength(3);
});

test("続けて切り替えたとき、遅れて届いた古い返事は使わない", async () => {
  const waiting: ((response: Response) => void)[] = [];
  vi.stubGlobal("fetch", vi.fn(() => new Promise<Response>((resolve) => waiting.push(resolve))));
  const wrapper = mount(App);
  await wrapper.get("input[type=checkbox]").setValue(true);
  waiting[1]!(reply([lessons[0]]));
  await flushPromises();
  waiting[0]!(reply(lessons));
  await flushPromises();
  expect(wrapper.findAll(".card")).toHaveLength(1);
});

test("0件のときは、その旨を出す", async () => {
  vi.stubGlobal("fetch", vi.fn(async () => reply([])));
  const wrapper = mount(App);
  await flushPromises();
  expect(wrapper.text()).toContain("いま募集しているレッスンはありません");
});
