package com.shumi365.digital.web.unit.product.sms.textsms.send;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.shumi365.digital.DigitalWebUnitApplication;
import com.shumi365.digital.biz.sms.send.domain.dto.SmsSendTaskAddDTO;
import com.shumi365.digital.biz.sms.send.domain.entity.SmsSendTask;
import com.shumi365.digital.biz.sms.send.domain.query.SmsSendTaskPageQuery;
import com.shumi365.digital.biz.sms.send.domain.vo.SmsSendTaskVO;
import com.shumi365.digital.biz.sms.send.service.ISmsSendTaskService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 短信发送模块单元测试
 *
 * 使用方式:
 * 1. 确保数据库已执行 sms_send_task / sms_send_task_item 建表SQL
 * 2. 确保配置文件中数据库/Redis连接正确
 * 3. 替换下方常量中的 account/signId/customerId/mobile 为真实值
 * 4. 右键运行单个测试方法即可
 */
@SpringBootTest(classes = DigitalWebUnitApplication.class)
@AutoConfigureMockMvc
public class SmsSendTest {

    // ==================== 测试参数（替换为真实值） ====================

    private static final String TEST_ACCOUNT = System.getenv().getOrDefault("TEST_SMS_ACCOUNT", "test-account");
    private static final Long TEST_SIGN_ID = Long.parseLong(System.getenv().getOrDefault("TEST_SMS_SIGN_ID", "1"));
    private static final Long TEST_CUSTOMER_ID = 1L;
    private static final String TEST_MOBILE = "13800138000";
    private static final String TEST_MOBILE_2 = "13800138001";

    @Autowired
    private ISmsSendTaskService smsSendTaskService;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    // ==================== 1. 创建任务测试 ====================

    /**
     * 普通短信发送（立即发送）
     */
    @Test
    public void testCreateNormalTask() {
        SmsSendTaskAddDTO addDTO = buildBaseAddDTO("普通短信发送-测试");
        addDTO.setScheduleType("IMMEDIATE");
        addDTO.setMobileList(Arrays.asList(TEST_MOBILE));

        Long taskId = smsSendTaskService.create(addDTO, TEST_CUSTOMER_ID);
        System.out.println("=== 普通任务创建成功, taskId=" + taskId + " ===");
    }

    /**
     * 变量短信发送（立即发送）
     */
    @Test
    public void testCreateVariableTask() {
        SmsSendTaskAddDTO addDTO = buildBaseAddDTO("变量短信发送-测试");
        addDTO.setTemplateCode("TPL_VARIABLE");
        addDTO.setContent("您好${name}，您的验证码是${code}，5分钟内有效。");
      //  addDTO.setReceiveType("VARIABLE_FILE");
        addDTO.setSendType("VARIABLE");
        addDTO.setScheduleType("IMMEDIATE");

        Map<String, String> var1 = new LinkedHashMap<>();
        var1.put("mobile", TEST_MOBILE);
        var1.put("name", "张三");
        var1.put("code", "1111");

        Map<String, String> var2 = new LinkedHashMap<>();
        var2.put("mobile", TEST_MOBILE_2);
        var2.put("name", "李四");
        var2.put("code", "2222");

        addDTO.setVariableDataList(Arrays.asList(var1, var2));

        Long taskId = smsSendTaskService.create(addDTO, TEST_CUSTOMER_ID);
        System.out.println("=== 变量任务创建成功, taskId=" + taskId + " ===");
    }

    /**
     * 单次定时发送（仅一次）
     * scheduledAt 传完整日期时间: yyyy-MM-dd HH:mm:ss
     */
    @Test
    public void testCreateOnceScheduledTask() {
        SmsSendTaskAddDTO addDTO = buildBaseAddDTO("单次定时短信-测试");
        addDTO.setTemplateCode("TPL_NOTIFY");
        addDTO.setContent("单次定时发送测试消息");
        addDTO.setScheduleType("ONCE");
        // 1分钟后执行
        String scheduledAt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
                .format(new Date(System.currentTimeMillis() + 60000));
        addDTO.setScheduledAt(scheduledAt);
        addDTO.setMobileList(Arrays.asList(TEST_MOBILE));

        Long taskId = smsSendTaskService.create(addDTO, TEST_CUSTOMER_ID);
        System.out.println("=== 单次定时任务创建成功, taskId=" + taskId + ", scheduledAt=" + scheduledAt + " ===");
    }

    /**
     * 循环定时发送（每天该时段）
     * scheduledAt 只传时分秒: HH:mm:ss → 后端自动生成 cronExpression
     */
    @Test
    public void testCreateDailyCronTask() {
        SmsSendTaskAddDTO addDTO = buildBaseAddDTO("每天定时短信-测试");
        addDTO.setTemplateCode("TPL_DAILY");
        addDTO.setContent("每天9点推送消息");
        addDTO.setScheduleType("CRON");
        // 每天 09:06:06 执行
        addDTO.setScheduledAt("09:06:06");
        addDTO.setTotalTimes(10); // 总共执行10次
        addDTO.setMobileList(Arrays.asList(TEST_MOBILE));

        Long taskId = smsSendTaskService.create(addDTO, TEST_CUSTOMER_ID);
        System.out.println("=== 每天定时任务创建成功, taskId=" + taskId +
                ", cron=6 6 9 * * ?(即每天09:06:06)" + " ===");
    }

    // ==================== 2. 查询测试 ====================

    @Test
    public void testPageQuery() {
        SmsSendTaskPageQuery pageQuery = new SmsSendTaskPageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(10);
        pageQuery.setCustomerId(TEST_CUSTOMER_ID);

        PageVo<SmsSendTask> result = smsSendTaskService.listByPage(pageQuery);
        System.out.println("=== 分页查询结果: 总数=" + result.getTotal() + " ===");
        if (result.getRows() != null) {
            for (SmsSendTask task : result.getRows()) {
                System.out.println(String.format("  id=%s, title=%s, status=%s, scheduleType=%s, total=%d, success=%d",
                        task.getId(), task.getTitle(), task.getTaskStatus(),
                        task.getScheduleType(), task.getTotalCount(), task.getSuccessCount()));
            }
        }
    }

    @Test
    public void testDetail() {
        SmsSendTaskPageQuery pageQuery = new SmsSendTaskPageQuery();
        pageQuery.setCustomerId(TEST_CUSTOMER_ID);
        PageVo<SmsSendTask> listResult = smsSendTaskService.listByPage(pageQuery);

        if (listResult.getRows() != null && !listResult.getRows().isEmpty()) {
            Long taskId = listResult.getRows().get(0).getId();
            SmsSendTaskVO vo = smsSendTaskService.detail(taskId);
            System.out.println("=== 任务详情 ===");
            System.out.println("  id=" + vo.getId());
            System.out.println("  title=" + vo.getTitle());
            System.out.println("  status=" + vo.getTaskStatus());
            System.out.println("  sendType=" + vo.getSendType());
            System.out.println("  scheduleType=" + vo.getScheduleType());
            System.out.println("  cronExpression=" + vo.getCronExpression());
            System.out.println("  totalCount=" + vo.getTotalCount());
            System.out.println("  successCount=" + vo.getSuccessCount());
            System.out.println("  progress=" + vo.getProgress());
        } else {
            System.out.println("=== 无任务数据 ===");
        }
    }

    // ==================== 3. 操作测试 ====================

    @Test
    public void testCancelTask() {
        // 先查询一个待发送的任务ID
        Long taskId = findFirstPendingTaskId();
        if (taskId == null) return;

        try {
            smsSendTaskService.cancel(taskId);
            System.out.println("=== 任务取消成功, taskId=" + taskId + " ===");
        } catch (Exception e) {
            System.out.println("取消失败: " + e.getMessage());
        }
    }

    @Test
    public void testPauseTask() {
        Long taskId = findFirstPendingTaskId();
        if (taskId == null) return;

        try {
            smsSendTaskService.pause(taskId);
            System.out.println("=== 任务暂停成功, taskId=" + taskId + " ===");
        } catch (Exception e) {
            System.out.println("暂停失败: " + e.getMessage());
        }
    }

    @Test
    public void testResumeTask() {
        Long taskId = 1L; // 需要手动指定一个已暂停的任务ID
        try {
            smsSendTaskService.resume(taskId);
            System.out.println("=== 任务恢复成功, taskId=" + taskId + " ===");
        } catch (Exception e) {
            System.out.println("恢复失败: " + e.getMessage());
        }
    }

    @Test
    public void testRetryFailedItems() {
        Long taskId = findFirstPendingTaskId();
        if (taskId == null) return;

        try {
            smsSendTaskService.retryFailedItems(taskId);
            System.out.println("=== 已提交重试, taskId=" + taskId + " ===");
        } catch (Exception e) {
            System.out.println("重试失败: " + e.getMessage());
        }
    }

    // ==================== 4. 全流程验证 ====================

    @Test
    public void testFullFlow() {
        System.out.println("===== 开始全流程测试 =====");

        // Step 1: 创建任务
        System.out.println("\n--- Step 1: 创建测试任务 ---");
        SmsSendTaskAddDTO addDTO = buildBaseAddDTO("全流程测试-" + System.currentTimeMillis());
        addDTO.setScheduleType("IMMEDIATE");
        addDTO.setMobileList(Arrays.asList(TEST_MOBILE));
        Long taskId = smsSendTaskService.create(addDTO, TEST_CUSTOMER_ID);
        System.out.println("创建结果: taskId=" + taskId);

        // Step 2: 分页查询
        System.out.println("\n--- Step 2: 分页查询 ---");
        SmsSendTaskPageQuery pq = new SmsSendTaskPageQuery();
        pq.setPageNum(1);
        pq.setPageSize(5);
        pq.setCustomerId(TEST_CUSTOMER_ID);
        PageVo<SmsSendTask> pageResult = smsSendTaskService.listByPage(pq);
        System.out.println("查询总数: " + pageResult.getTotal());

        // Step 3: 详情查看
        System.out.println("\n--- Step 3: 任务详情 ---");
        SmsSendTaskVO detail = smsSendTaskService.detail(taskId);
        System.out.println(String.format("详情: title=%s, status=%s, total=%d",
                detail.getTitle(), detail.getTaskStatus(), detail.getTotalCount()));

        // Step 4: 取消
        System.out.println("\n--- Step 4: 取消任务 ---");
        smsSendTaskService.cancel(taskId);
        System.out.println("取消完成");

        System.out.println("\n===== 全流程测试完成 =====");
    }

    // ==================== 5. HTTP接口调用 ====================

    @Test
    public void testCreateTaskByHttp() throws Exception {
        Map<String, Object> body = new HashMap<>();
        body.put("title", "接口测试-普通短信-" + System.currentTimeMillis());
        body.put("account", TEST_ACCOUNT);
        body.put("signId", String.valueOf(TEST_SIGN_ID));
        body.put("templateCode", "TPL_VERIFY");
        body.put("content", "您的验证码是：1234，5分钟内有效。");
        body.put("receiveType", "MANUAL");
        body.put("sendType", "NORMAL");
        body.put("scheduleType", "IMMEDIATE");
        body.put("mobileList", Arrays.asList(TEST_MOBILE));

        doHttpPost("/smsSend/task", body);
    }

    @Test
    public void testCreateOnceScheduledTaskByHttp() throws Exception {
        Map<String, Object> body = new HashMap<>();
        body.put("title", "接口测试-单次定时-" + System.currentTimeMillis());
        body.put("account", TEST_ACCOUNT);
        body.put("signId", String.valueOf(TEST_SIGN_ID));
        body.put("templateCode", "TPL_VERIFY");
        body.put("content", "定时发送测试消息");
        body.put("receiveType", "MANUAL");
        body.put("sendType", "NORMAL");
        body.put("scheduleType", "ONCE");
        // 完整日期时间
        body.put("scheduledAt", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
                .format(new Date(System.currentTimeMillis() + 120000)));
        body.put("mobileList", Arrays.asList(TEST_MOBILE));

        doHttpPost("/smsSend/task", body);
    }

    @Test
    public void testCreateDailyCronTaskByHttp() throws Exception {
        Map<String, Object> body = new HashMap<>();
        body.put("title", "接口测试-每天定时-" + System.currentTimeMillis());
        body.put("account", TEST_ACCOUNT);
        body.put("signId", String.valueOf(TEST_SIGN_ID));
        body.put("templateCode", "TPL_DAILY");
        body.put("content", "每天推送消息");
        body.put("receiveType", "MANUAL");
        body.put("sendType", "NORMAL");
        body.put("scheduleType", "CRON");           // 每天该时段
        body.put("scheduledAt", "08:30:00");        // 只传时分秒，后端自动转cron
        body.put("totalTimes", 5);
        body.put("mobileList", Arrays.asList(TEST_MOBILE));

        doHttpPost("/smsSend/task", body);
    }

    @Test
    public void testCreateVariableTaskByHttp() throws Exception {
        Map<String, Object> varData = new HashMap<>();
        varData.put("mobile", TEST_MOBILE);
        varData.put("name", "王五");
        varData.put("code", "9999");

        Map<String, Object> body = new HashMap<>();
        body.put("title", "接口测试-变量短信-" + System.currentTimeMillis());
        body.put("account", TEST_ACCOUNT);
        body.put("signId", String.valueOf(TEST_SIGN_ID));
        body.put("templateCode", "TPL_VARIABLE");
        body.put("content", "您好${name}，您的验证码是${code}。");
        body.put("receiveType", "VARIABLE_FILE");
        body.put("sendType", "VARIABLE");
        body.put("scheduleType", "IMMEDIATE");
        body.put("variableDataList", Arrays.asList(varData));

        doHttpPost("/smsSend/task", body);
    }

    // ==================== 私有工具方法 ====================

    private SmsSendTaskAddDTO buildBaseAddDTO(String title) {
        SmsSendTaskAddDTO dto = new SmsSendTaskAddDTO();
        dto.setTitle(title);
        dto.setAccount(TEST_ACCOUNT);
        dto.setSignId(TEST_SIGN_ID);
        dto.setTemplateCode("TPL_VERIFY");
        dto.setContent("您的验证码是：1234，5分钟内有效。");
    //    dto.setReceiveType("MANUAL");
        dto.setSendType("NORMAL");
        return dto;
    }

    private Long findFirstPendingTaskId() {
        SmsSendTaskPageQuery query = new SmsSendTaskPageQuery();
        query.setCustomerId(TEST_CUSTOMER_ID);
        query.setPageSize(1);
        PageVo<SmsSendTask> result = smsSendTaskService.listByPage(query);
        if (result.getRows() != null && !result.getRows().isEmpty()) {
            Long taskId = result.getRows().get(0).getId();
            System.out.println("查到任务ID: " + taskId);
            return taskId;
        } else {
            System.out.println("无可用任务数据，请先创建任务");
            return null;
        }
    }

    private void doHttpPost(String url, Map<String, Object> body) throws Exception {
        String jsonBody = objectMapper.writeValueAsString(body);
        System.out.println("请求URL: " + url);
        System.out.println("请求参数: " + jsonBody);

        MvcResult result = mockMvc.perform(
                        MockMvcRequestBuilders.post(url)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(jsonBody)
                                .characterEncoding(StandardCharsets.UTF_8)
                )
                .andReturn();

        int status = result.getResponse().getStatus();
        String content = result.getResponse().getContentAsString(StandardCharsets.UTF_8);
        System.out.println("响应状态: " + status);
        System.out.println("响应内容: " + content);
    }
}
