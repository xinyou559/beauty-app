package com.beauty.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicLong;

/**
 * ID生成工具类
 *
 * @author 后端开发团队
 * @version 1.0.0
 * <p>
 * 功能说明：
 * 1. 生成各种业务ID
 * 2. 保证ID的唯一性和可读性
 * </p>
 */
public class IdGeneratorUtil {

    /**
     * 日期格式化器（yyyyMMdd）
     */
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");

    /**
     * 原子计数器，保证同一毫秒内的序列号唯一
     */
    private static final AtomicLong SEQUENCE = new AtomicLong(0);

    /**
     * 上一次生成ID时的毫秒值
     */
    private static long lastTimestamp = -1;

    /**
     * 商户ID前缀
     */
    private static final String MERCHANT_PREFIX = "MER";

    /**
     * 技师ID前缀
     */
    private static final String TECHNICIAN_PREFIX = "TECH";

    /**
     * 服务ID前缀
     */
    private static final String SERVICE_PREFIX = "SVC";

    /**
     * 订单ID前缀
     */
    private static final String ORDER_PREFIX = "ORD";

    /**
     * 用户ID前缀
     */
    private static final String USER_PREFIX = "USER";

    /**
     * 生成商户ID
     * <p>
     * 格式：MER + yyyyMMdd + 8位序号
     * 示例：MER2026042900000001
     *
     * @return 商户ID
     */
    public static String generateMerchantId() {
        return MERCHANT_PREFIX + generateDateBasedId();
    }

    /**
     * 生成技师ID
     * <p>
     * 格式：TECH + yyyyMMdd + 8位序号
     * 示例：TECH2026042900000001
     *
     * @return 技师ID
     */
    public static String generateTechnicianId() {
        return TECHNICIAN_PREFIX + generateDateBasedId();
    }

    /**
     * 生成服务项目ID
     * <p>
     * 格式：SVC + yyyyMMdd + 8位序号
     * 示例：SVC2026042900000001
     *
     * @return 服务项目ID
     */
    public static String generateServiceId() {
        return SERVICE_PREFIX + generateDateBasedId();
    }

    /**
     * 生成订单ID
     * <p>
     * 格式：ORD + yyyyMMdd + 8位序号
     * 示例：ORD2026042900000001
     *
     * @return 订单ID
     */
    public static String generateOrderId() {
        return ORDER_PREFIX + generateDateBasedId();
    }

    /**
     * 生成用户ID
     * <p>
     * 格式：USER + yyyyMMdd + 8位序号
     * 示例：USER2026042900000001
     *
     * @return 用户ID
     */
    public static String generateUserId() {
        return USER_PREFIX + generateDateBasedId();
    }

    /**
     * 生成基于日期的ID
     * <p>
     * 格式：yyyyMMdd + 8位序号
     * 示例：2026042900000001
     *
     * @return 基于日期的ID
     */
    private static String generateDateBasedId() {
        long timestamp = System.currentTimeMillis();
        String dateStr = LocalDateTime.now().format(DATE_FORMATTER);

        // 如果当前毫秒与上次相同，则递增序列号
        if (timestamp == lastTimestamp) {
            long sequence = SEQUENCE.incrementAndGet() & 0xFFFFL;
            return dateStr + String.format("%08d", sequence);
        }

        // 如果毫秒不同，则重置序列号
        SEQUENCE.set(0);
        lastTimestamp = timestamp;
        return dateStr + "00000001";
    }

    /**
     * 生成短UUID（去掉横线）
     *
     * @return 短UUID字符串
     */
    public static String generateShortUuid() {
        return java.util.UUID.randomUUID().toString().replace("-", "");
    }
}
