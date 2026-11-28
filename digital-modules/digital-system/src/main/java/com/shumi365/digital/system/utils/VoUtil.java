package com.shumi365.digital.system.utils;

import cn.hutool.core.bean.BeanUtil;
import com.shumi365.digital.system.domain.entity.SysMenu;
import com.shumi365.digital.system.vo.MenuVo;

/**
 * @author qun
 */
public class VoUtil {

    public static MenuVo permissionToMenuVo(SysMenu menu) {

        MenuVo menuVo = new MenuVo();
        BeanUtil.copyProperties(menu, menuVo);
        return menuVo;
    }
}
