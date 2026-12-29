# tea-lesson-java

[紅茶教室アプリ](https://github.com/soufairy/tea-lesson)の「レッスン一覧」を、Vue.js、Java（Spring Boot）、[uroboroSQL](https://github.com/future-architect/uroborosql) で作り直す学習用プロジェクトです。データはすべて見本で、本番のデータベースにはつながりません。

## しくみ

```
画面（Vue） → LessonController → LessonService → LessonDao → SQLファイル → データベース
               窓口              業務の決まり     出し入れ     2WaySQL
```

| 見る場所 | 内容 |
|---|---|
| `frontend/src/App.vue` | 画面の全体 |
| `frontend/src/components/LessonCard.vue` | レッスン1件分の見た目 |
| `frontend/src/composables/useLessons.ts` | 読み込みと、画面の状態 |
| `lesson/LessonController.java` | 依頼を受けて、返事をする |
| `lesson/LessonService.java` | 募集中・追加募集・満席の決まり |
| `lesson/LessonDao.java` | SQLファイルを呼ぶ |
| `src/main/resources/sql/lesson/` | SQL（2WaySQL） |
| `docs/openapi.yaml` | APIの仕様書 |

## 動かす

必要なもの：Java 21、Node.js 22以上（Mavenは、最初の起動のときに自動で用意されます）

黒い画面（ターミナル）を2つ開き、それぞれで実行します。

1つ目：Java（窓口）

```
.\mvnw.cmd spring-boot:run
```

2つ目：Vue（画面）

```
cd frontend
npm install
npm run dev
```

ブラウザで http://localhost:5173 を開くと、画面が出ます（動かしている間だけ、自分のPCから見られます）。

窓口の返事をそのまま見たいとき

- 一覧：http://localhost:8080/api/lessons
- 空きのある日だけ：http://localhost:8080/api/lessons?availableOnly=true

止めるときは `Ctrl + C`。

### SQLを打つ

Javaを動かしたまま http://localhost:8080/h2-console を開き、次のとおり入れて「Connect」を押します。

| 欄 | 入れるもの |
|---|---|
| JDBC URL | `jdbc:h2:mem:tea` |
| User Name | `sa` |
| Password | 空のまま |

```
select * from lessons;
```

書き換えてもかまいません。Javaを起動し直すと、見本のデータに戻ります。

### 自分のPCのPostgreSQLで動かす

入れたデータは、Javaを止めても残ります。PostgreSQL 17を入れたあと、最初の1回だけ、練習用のDBを作ります（パスワードは、PostgreSQLを入れたときに決めたもの）。

```
"C:\Program Files\PostgreSQL\17\bin\psql.exe" -U postgres -f db-setup\create.sql
```

起動のときに `postgres` を指定します。

```
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=postgres
```

DBeaverなどでつなぐときは、ホスト `localhost`、ポート `5432`、データベース・ユーザー・パスワードはどれも `tea` です。最初の状態に戻したいときは `db-setup\reset.sql` を実行し、Javaを起動し直します。

Dockerがあるなら、`docker compose up -d` でも用意できます（この場合 `create.sql` は不要）。

MacやLinuxでは、`.\mvnw.cmd` を `./mvnw` に読み替えてください。

## テスト

```
.\mvnw.cmd test
cd frontend && npm test
```

GitHubにpushすると、H2とPostgreSQLの両方で自動で走ります（Actionsタブ）。

## 2WaySQLとは

`/*themeId*/1` のように、値をコメントで書くSQLです。Javaから呼ぶとコメントの名前の値が入り、SQLツールにそのまま貼ると `1` で動きます。同じファイルが両方で使えるので「2Way」と呼びます。

## 書き方

SQLは[フューチャーのSQLコーディング規約（PostgreSQL）](https://future-architect.github.io/coding-standards)に寄せています。
