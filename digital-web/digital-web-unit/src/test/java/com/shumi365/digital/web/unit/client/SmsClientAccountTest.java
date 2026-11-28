package com.shumi365.digital.web.unit.client;

import com.baomidou.mybatisplus.core.MybatisConfiguration;
import com.baomidou.mybatisplus.core.metadata.TableInfoHelper;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountAddDTO;
import com.shumi365.digital.biz.sms.account.domain.entity.*;
import com.shumi365.digital.biz.sms.account.domain.query.SmsAccountPageQuery;
import com.shumi365.digital.biz.sms.account.mapper.*;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountCmppService;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountHttpService;
import com.shumi365.digital.biz.sms.account.service.impl.SmsAccountServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import org.apache.ibatis.builder.MapperBuilderAssistant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/** Exercises account creation without a Spring context, database or SMS provider. */
class SmsClientAccountTest {
    private SmsAccountMapper accountMapper;
    private SmsAccountConfigMapper configMapper;
    private SmsAccountOperatorMapper operatorMapper;
    private SmsAccountPushMapper pushMapper;
    private SmsAccountCheckIpMapper checkIpMapper;
    private ISmsAccountCmppService cmppService;
    private ISmsAccountHttpService httpService;
    private SmsAccountServiceImpl service;

    @BeforeEach
    void setUp() {
        accountMapper = mock(SmsAccountMapper.class);
        configMapper = mock(SmsAccountConfigMapper.class);
        operatorMapper = mock(SmsAccountOperatorMapper.class);
        pushMapper = mock(SmsAccountPushMapper.class);
        checkIpMapper = mock(SmsAccountCheckIpMapper.class);
        cmppService = mock(ISmsAccountCmppService.class);
        httpService = mock(ISmsAccountHttpService.class);
        service = new SmsAccountServiceImpl(configMapper, operatorMapper, pushMapper,
                checkIpMapper, cmppService, httpService);
        ReflectionTestUtils.setField(service, "baseMapper", accountMapper);
    }

    @Test
    void createsHttpAccountWithoutBillingParameters() {
        when(httpService.queryMinUnusedAccount()).thenReturn("test-http-account");
        SmsAccountAddDTO dto = account("http");
        dto.setCheckIps(Collections.singletonList("192.0.2.10"));

        service.addAccount(dto, 42L);

        ArgumentCaptor<SmsAccount> account = ArgumentCaptor.forClass(SmsAccount.class);
        verify(accountMapper).insert(account.capture());
        assertEquals(7L, account.getValue().getCustomerId());
        assertEquals(42L, account.getValue().getRouterId());
        assertEquals("test-http-account", account.getValue().getAccount());
        assertEquals("Client account", account.getValue().getAccountName());
        ArgumentCaptor<SmsAccountHttp> protocol = ArgumentCaptor.forClass(SmsAccountHttp.class);
        verify(httpService).save(protocol.capture());
        assertFalse(protocol.getValue().getPassword().isEmpty());
        verifyNoInteractions(cmppService);

        ArgumentCaptor<SmsAccountPush> push = ArgumentCaptor.forClass(SmsAccountPush.class);
        verify(pushMapper).insert(push.capture());
        assertEquals(1, push.getValue().getPushReportStatus());
        assertEquals(1, push.getValue().getPushMoStatus());
        ArgumentCaptor<SmsAccountCheckIp> ip = ArgumentCaptor.forClass(SmsAccountCheckIp.class);
        verify(checkIpMapper).insert(ip.capture());
        assertEquals("192.0.2.10", ip.getValue().getIp());
        assertEquals(7L, ip.getValue().getCustomerId());
        verify(operatorMapper).insert(any(SmsAccountOperator.class));
        ArgumentCaptor<SmsAccountConfig> config = ArgumentCaptor.forClass(SmsAccountConfig.class);
        verify(configMapper).insert(config.capture());
        assertEquals(1, config.getValue().getSignType());
        assertEquals(1, config.getValue().getAuditingType());
    }

    @Test
    void createsCmppAccountAndKeepsProtocolAndCallbackDefaults() {
        when(cmppService.queryMinUnusedAccount()).thenReturn("test-cmpp-account");
        SmsAccountAddDTO dto = account("cmpp2.0");
        dto.setSrcId("10690000");

        service.addAccount(dto, 42L);

        ArgumentCaptor<SmsAccountCmpp> protocol = ArgumentCaptor.forClass(SmsAccountCmpp.class);
        verify(cmppService).save(protocol.capture());
        assertEquals("10690000", protocol.getValue().getSrcId());
        assertEquals(1, protocol.getValue().getSocketCount());
        assertEquals(100, protocol.getValue().getSpeed());
        assertFalse(protocol.getValue().getSharedSecret().isEmpty());
        ArgumentCaptor<SmsAccountPush> push = ArgumentCaptor.forClass(SmsAccountPush.class);
        verify(pushMapper).insert(push.capture());
        assertEquals(0, push.getValue().getPushReportStatus());
        assertEquals(0, push.getValue().getPushMoStatus());
        verifyNoInteractions(httpService, checkIpMapper);
    }

    @Test
    void stillRejectsMissingCustomerAndUnsupportedProtocol() {
        SmsAccountAddDTO missingCustomer = account("http");
        missingCustomer.setCustomerId(null);
        assertThrows(MyException.class, () -> service.addAccount(missingCustomer, 42L));
        assertThrows(MyException.class, () -> service.addAccount(account("unsupported"), 42L));
        verifyNoInteractions(accountMapper, httpService, cmppService);
    }

    @Test
    void accountQueriesKeepCustomerScopeAndOperatorFilters() {
        TableInfoHelper.initTableInfo(new MapperBuilderAssistant(new MybatisConfiguration(), ""), SmsAccount.class);
        SmsAccountPageQuery query = new SmsAccountPageQuery();
        query.setCustomerId(7L);
        query.setStatusCm(0);
        com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<SmsAccount> wrapper = query.addLambdaQueryCondition();
        String sql = wrapper.getSqlSegment();
        assertTrue(sql.contains("customer_id"));
        assertTrue(wrapper.getParamNameValuePairs().containsValue(7L));
        assertTrue(sql.contains("sms_account_operator"));
        assertFalse(sql.contains("payment"));
    }

    private SmsAccountAddDTO account(String protocol) {
        SmsAccountAddDTO dto = new SmsAccountAddDTO();
        dto.setCustomerId(7L);
        dto.setAccountName(" Client account ");
        dto.setProductCode("textSms");
        dto.setBusinessType("test-business");
        dto.setProtocolType(protocol);
        return dto;
    }
}
