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

import cn.hutool.core.util.ReUtil;
import top.continew.admin.common.constant.RegexConstants;

import java.util.List;

/**
 * SQL 工具类
 *
 * @author luoqiz
 * @since 5.0.0
 */
public class SqlUtils {

    private SqlUtils() {
    }

    /**
     * 提取 SQL 中的 MyBatis 占位符参数名
     *
     * <p>支持 {@code #{name}}、{@code #{name,jdbcType=VARCHAR}}、{@code #{item.name}}、
     * {@code #{list[0].id}} 等写法，仅返回参数名部分，忽略 jdbcType 等附加配置。</p>
     *
     * <pre>{@code
     * SqlUtils.extractPlaceholders("SELECT * FROM t WHERE name = #{name} AND age > #{age}")
     * // => [name, age]
     * }</pre>
     *
     * @param sql SQL 语句
     * @return 占位符参数名列表（按出现顺序，可能包含重复项）
     */
    public static List<String> extractPlaceholders(String sql) {
        return ReUtil.findAllGroup1(RegexConstants.SQL_PLACEHOLDER, sql);
    }

    /**
     * 移除 SQL 中的 MyBatis 占位符标记，仅保留参数名
     *
     * <p>用于将 MyBatis 语句转换为可被其他 SQL 解析器识别的形式，例如
     * {@code WHERE name = #{name}} 转换为 {@code WHERE name = name}。</p>
     *
     * @param sql SQL 语句
     * @return 移除占位符标记后的 SQL
     */
    public static String removePlaceholders(String sql) {
        return ReUtil.replaceAll(sql, RegexConstants.SQL_PLACEHOLDER, "$1");
    }
}
