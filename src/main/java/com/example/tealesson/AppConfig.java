package com.example.tealesson;

import java.time.Clock;
import java.time.ZoneId;
import javax.sql.DataSource;
import jp.co.future.uroborosql.UroboroSQL;
import jp.co.future.uroborosql.config.SqlConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** 部品の準備。 */
@Configuration
public class AppConfig {

    /** uroboroSQL に、どのデータベースを使うかを教える。 */
    @Bean
    public SqlConfig sqlConfig(DataSource dataSource) {
        return UroboroSQL.builder(dataSource).build();
    }

    /** 「今日」を日本時間で決める。部品にしておくと、テストで日付を固定できる。 */
    @Bean
    public Clock clock() {
        return Clock.system(ZoneId.of("Asia/Tokyo"));
    }
}
