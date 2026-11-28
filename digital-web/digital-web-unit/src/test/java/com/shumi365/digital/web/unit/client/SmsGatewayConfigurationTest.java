package com.shumi365.digital.web.unit.client;

import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayAddDTO;
import com.shumi365.digital.biz.sms.gateway.domain.dto.SmsGatewayHttpAddDTO;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGateway;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewayConfig;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewayHttp;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewayOperator;
import com.shumi365.digital.biz.sms.gateway.mapper.SmsGatewayMapper;
import com.shumi365.digital.biz.sms.gateway.service.*;
import com.shumi365.digital.biz.sms.gateway.service.impl.SmsGatewayServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.system.service.ISysDictDataService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SmsGatewayConfigurationTest {
    @Test
    void createsHttpGatewayWithOnlyProtocolAndSmsConfiguration() {
        SmsGatewayMapper mapper = mock(SmsGatewayMapper.class);
        ISmsGatewayHttpService http = mock(ISmsGatewayHttpService.class);
        ISmsGatewayOperatorService operator = mock(ISmsGatewayOperatorService.class);
        ISmsGatewayConfigService config = mock(ISmsGatewayConfigService.class);
        SmsGatewayServiceImpl service = new SmsGatewayServiceImpl(operator, config,
                mock(ISmsGatewayCmppService.class), mock(ISmsGatewaySgipService.class),
                mock(ISmsGatewaySmgpService.class), http, mock(ISysDictDataService.class),
                mock(ISmsGatewayCheckIpService.class));
        ReflectionTestUtils.setField(service, "baseMapper", mapper);
        SmsGatewayAddDTO dto = gateway("http");
        SmsGatewayHttpAddDTO protocol = new SmsGatewayHttpAddDTO();
        protocol.setAccessUrl("https://sms.example.invalid/send");
        protocol.setUserName("test-only-user");
        protocol.setPassword("test-only-password");
        dto.setHttpProtocol(protocol);

        service.addGateway(dto);

        ArgumentCaptor<SmsGateway> gateway = ArgumentCaptor.forClass(SmsGateway.class);
        verify(mapper).insert(gateway.capture());
        assertEquals(7L, gateway.getValue().getSupplierId());
        assertEquals("2001", gateway.getValue().getGateway());
        assertEquals("http", gateway.getValue().getProtocolType());
        ArgumentCaptor<SmsGatewayHttp> httpConfig = ArgumentCaptor.forClass(SmsGatewayHttp.class);
        verify(http).save(httpConfig.capture());
        assertEquals(protocol.getAccessUrl(), httpConfig.getValue().getAccessUrl());
        verify(operator).save(any(SmsGatewayOperator.class));
        verify(config).save(any(SmsGatewayConfig.class));
    }

    @ParameterizedTest
    @ValueSource(strings = {"cmpp2.0", "cmpp3.0", "sgip", "smgp", "http"})
    void stillRequiresConfigurationForTheSelectedProtocol(String protocol) {
        assertThrows(MyException.class, () -> gateway(protocol).validate());
    }

    private SmsGatewayAddDTO gateway(String protocol) {
        SmsGatewayAddDTO dto = new SmsGatewayAddDTO();
        dto.setSupplierId(7L);
        dto.setGatewayName("Test gateway");
        dto.setProductCode("textSms");
        dto.setBusinessType("test-business");
        dto.setProtocolType(protocol);
        return dto;
    }
}
