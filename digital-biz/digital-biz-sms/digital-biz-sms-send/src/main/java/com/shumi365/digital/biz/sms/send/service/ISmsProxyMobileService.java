package com.shumi365.digital.biz.sms.send.service;

import com.shumi365.digital.biz.sms.send.domain.vo.SmsProxyMobileCountVO;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.web.multipart.MultipartFile;
import com.shumi365.digital.biz.sms.send.domain.entity.SmsProxyMobile;
import com.shumi365.digital.biz.sms.send.domain.query.SmsProxyMobilePageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;

import java.util.List;

public interface ISmsProxyMobileService extends BaseService<SmsProxyMobile> {

    /**
     * 分页查询
     */
    PageVo<SmsProxyMobile> listByPage(SmsProxyMobilePageQuery pageQuery);

    /**
     * 查询所有代发手机号列表
     */
    List<SmsProxyMobile> listAll();

    /**
     * 根据手机号查询
     */
    SmsProxyMobile selectByMobile(String mobile);

    /**
     * 添加
     * @return uniqueKey 唯一标识
     */
    Long addManual(List<String> mobiles , String source);



    /**
     * Excel导入
     * @return uniqueKey 唯一标识
     */
    Long importExcel(MultipartFile file);

    /**
     * 模板变量导入(手机号+变量列)
     * @return 导入统计信息（包含uniqueKey、各状态数量、变量列数、警告信息）
     */
    SmsProxyMobileCountVO importVariableTemplate(MultipartFile file);

    /**
     * 根据uniqueKey统计各状态数量
     */
    SmsProxyMobileCountVO countByUniqueKey(Long uniqueKey);
}
