package com.shumi365.digital.core.config.mybatisplus;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.shumi365.digital.core.common.enums.YesOrNoStatusEnum;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * 字段填充审计
 * @author qun
 */
@Slf4j
@Component
public class MyMetaObjectHandler implements MetaObjectHandler {
    private final static String CREATE_TIME = "createTime";
    private final static String CREATE_BY = "createBy";
    private final static String UPDATE_TIME = "updateTime";
    private final static String UPDATE_BY = "updateBy";
    private final static String DEL_FLAG = "delFlag";

    @Override
    public void insertFill(MetaObject metaObject) {

        boolean hasDelFlag= metaObject.hasSetter(DEL_FLAG);
        if (hasDelFlag) {
            Object delFlag = metaObject.getValue(DEL_FLAG);
            if (ObjectUtil.isNull(delFlag)) {
                strictInsertFill(metaObject, DEL_FLAG, Integer.class, YesOrNoStatusEnum.NO.getValue());
            }
        }

        Long loginId = getLoginId();
        if (loginId != null) {
            strictInsertFill(metaObject, CREATE_BY, Long.class, loginId);
            strictInsertFill(metaObject, UPDATE_BY, Long.class, loginId);
        }
        strictInsertFill(metaObject, CREATE_TIME, Date.class, new Date());
        strictInsertFill(metaObject, UPDATE_TIME, Date.class, new Date());
    }

    @Override
    public void updateFill(MetaObject metaObject) {

        Long loginId = getLoginId();
        if (loginId != null) {
            strictUpdateFill(metaObject, UPDATE_BY, Long.class, loginId);
        }
        strictUpdateFill(metaObject, UPDATE_TIME, Date.class, new Date());
    }

    private Long getLoginId() {
        Long loginId = null;
        try {
            loginId = StpUtil.getLoginIdAsLong();
        } catch (Exception e) {

        }
        return loginId;
    }
}


