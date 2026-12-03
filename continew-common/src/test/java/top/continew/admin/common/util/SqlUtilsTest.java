/*
 * Copyright (c) 2022-present Charles7c Authors. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package top.continew.admin.common.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

/**
 * SQL 工具类测试
 *
 * @author luoqiz
 * @since 5.0.0
 */
class SqlUtilsTest {

    @Test
    void shouldExtractSimplePlaceholders() {
        String sql =
            "SELECT id, user_name, age FROM users WHERE user_name = #{userName} AND age > #{minAge}";
        assertEquals(List.of("userName", "minAge"), SqlUtils.extractPlaceholders(sql));
    }

    @Test
    void shouldIgnoreJdbcTypeAndOtherOptions() {
        String sql =
            "INSERT INTO users (name, age) VALUES (#{name,jdbcType=VARCHAR}, #{age,jdbcType=INTEGER})";
        assertEquals(List.of("name", "age"), SqlUtils.extractPlaceholders(sql));
    }

    @Test
    void shouldKeepPropertyPathAndIndex() {
        String sql = "SELECT * FROM t WHERE a = #{item.name} AND b = #{list[0].id}";
        assertEquals(List.of("item.name", "list[0].id"), SqlUtils.extractPlaceholders(sql));
    }

    @Test
    void shouldReturnEmptyListWhenNoPlaceholder() {
        assertEquals(List.of(), SqlUtils.extractPlaceholders("SELECT 1 FROM dual"));
    }

    @Test
    void shouldRemovePlaceholdersWithOptions() {
        String sql = "SELECT * FROM t WHERE name = #{name,jdbcType=VARCHAR} AND age > #{age}";
        assertEquals("SELECT * FROM t WHERE name = name AND age > age",
            SqlUtils.removePlaceholders(sql));
    }
}
