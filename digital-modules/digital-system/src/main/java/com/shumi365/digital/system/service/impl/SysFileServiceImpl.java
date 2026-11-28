package com.shumi365.digital.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.system.domain.entity.SysFile;
import com.shumi365.digital.system.domain.query.SysFilePageQuery;
import com.shumi365.digital.system.domain.vo.SysFileVo;
import com.shumi365.digital.system.mapper.SysFileMapper;
import com.shumi365.digital.system.service.ISysFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 文件管理接口实现
 * @author qun
 */
@Slf4j
@Service
public class SysFileServiceImpl extends BaseServiceImpl<SysFileMapper, SysFile> implements ISysFileService {

    @Autowired
    private RedisTemplateHelper redisTemplate;

    @Override
    public PageVo<SysFileVo> listByPage(SysFilePageQuery pageQuery) {
        Page<SysFile> page = this.page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        List<SysFileVo> records = BeanUtil.copyToList(page.getRecords(), SysFileVo.class);
        return PageVoUtil.create(records, page.getTotal());
    }

    @Override
    public void deleteSysFileByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SysFile sysFile = getById(id);
            if (null != sysFile) {
                removeById(id);
            }
        }
    }
}