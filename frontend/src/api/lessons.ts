// 窓口（Java）とのやりとり。形は docs/openapi.yaml と、Java の LessonResponse に合わせる

export type LessonStatus = "OPEN" | "EXTRA" | "FULL";

export interface Lesson {
  id: number;
  themeName: string;
  lessonDate: string;
  startTime: string;
  endTime: string;
  fee: number;
  capacity: number;
  status: LessonStatus;
  /** 追加募集のときだけ入る */
  seatsLeft: number | null;
}

export async function fetchLessons(availableOnly: boolean): Promise<Lesson[]> {
  const response = await fetch(`/api/lessons?availableOnly=${availableOnly}`);
  if (!response.ok) throw new Error(`レッスンを読み込めませんでした（${response.status}）`);
  return response.json();
}
