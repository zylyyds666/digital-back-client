package com.shumi365.digital.biz.sms.register.service;

import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomContactAddDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomContactUpdateDTO;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomContact;
import com.shumi365.digital.biz.sms.register.domain.query.SmsRegisterCustomContactPageQuery;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;

import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

/**
 * 通讯录联系人管理接口
 */
public interface ISmsRegisterCustomContactService extends BaseService<SmsRegisterCustomContact> {

    /**
     * 分页查询
     * @param pageQuery 参数
     * @return 分页结果
     */
    PageVo<SmsRegisterCustomContact> listByPage(SmsRegisterCustomContactPageQuery pageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return 联系人
     */
    SmsRegisterCustomContact selectById(Long id);

    /**
     * 添加联系人
     * @param addDTO 新增参数
     * @param customerId 客户Id
     */
    void add(SmsRegisterCustomContactAddDTO addDTO, Long customerId);

    /**
     * 批量添加联系人
     * @param addList 新增参数列表
     * @param customerId 客户Id
     */
    void addBatch(List<SmsRegisterCustomContactAddDTO> addList, Long customerId);

    /**
     * Excel导入联系人
     * @param file Excel文件
     * @param groupId 目标分组ID(null=未分组)
     * @param customerId 客户Id
     * @return 导入数量
     */
    int importExcel(MultipartFile file, Long groupId, Long customerId);

    /**
     * 导出联系人Excel
     * @param pageQuery 查询条件（用于筛选）
     * @param response HTTP响应
     */
    void export(SmsRegisterCustomContactPageQuery pageQuery, HttpServletResponse response);

    /**
     * 修改联系人
     * @param updateDTO 修改参数
     */
    void update(SmsRegisterCustomContactUpdateDTO updateDTO);

    /**
     * 删除联系人
     * @param ids 主键数组
     */
    void delete(Long[] ids);

    /**
     * 移动联系人到指定分组
     * @param ids 联系人id数组
     * @param groupId 目标分组ID(null=移到未分组)
     */
    void moveToGroup(Long[] ids, Long groupId);

    /**
     * 复制联系人到指定分组
     * @param ids 联系人id数组
     * @param groupId 目标分组ID(null=复制到未分组)
     * @return 复制数量
     */
    int copyToGroup(Long[] ids, Long groupId);

    /**
     * 统计各分组的联系人数量（含未分组）
     * @param customerId 客户Id
     * @return {totalCount:总数, ungroupedCount:未分组数, groupCounts:{groupId:count,...}}
     */
    Map<String, Object> countByGroup(Long customerId);
}
