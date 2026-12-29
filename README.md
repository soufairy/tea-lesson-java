# tea-lesson-java

[紅茶教室アプリ](https://github.com/soufairy/tea-lesson)の「レッスン一覧」を、Java（Spring Boot）と [uroboroSQL](https://github.com/future-architect/uroborosql) で作り直す学習用プロジェクトです。データはすべて見本で、本番のデータベースにはつながりません。

## しくみ

```
ブラウザ → LessonController → LessonService → LessonDao → SQLファイル → データベース
            窓口              業務の決まり     出し入れ     2WaySQL
```

| 見る場所 | 内容 |
|---|---|
| `lesson/LessonController.java` | 依頼を受けて、返事をする |
| `lesson/LessonService.java` | 募集中・追加募集・満席の決まり |
| `lesson/LessonDao.java` | SQLファイルを呼ぶ |
| `src/main/resources/sql/lesson/` | SQL（2WaySQL） |
| `docs/openapi.yaml` | APIの仕様書 |

## 動かす

必要なもの：Java 21 と Maven

```
mvn spring-boot:run
```

ブラウザで開く（動かしている間だけ、自分のPCから見られます）

- 一覧：http://localhost:8080/api/lessons
- 空きのある日だけ：http://localhost:8080/api/lessons?availableOnly=true

止めるときは `Ctrl + C`。

### PostgreSQLで動かす（Dockerがあるとき）

```
docker compose up -d
mvn spring-boot:run -Dspring-boot.run.profiles=postgres
```

## テスト

```
mvn test
```

GitHubにpushすると、H2とPostgreSQLの両方で自動で走ります（Actionsタブ）。

## 2WaySQLとは

`/*themeId*/1` のように、値をコメントで書くSQLです。Javaから呼ぶとコメントの名前の値が入り、SQLツールにそのまま貼ると `1` で動きます。同じファイルが両方で使えるので「2Way」と呼びます。

## 書き方

SQLは[フューチャーのSQLコーディング規約（PostgreSQL）](https://future-architect.github.io/coding-standards)に寄せています。
