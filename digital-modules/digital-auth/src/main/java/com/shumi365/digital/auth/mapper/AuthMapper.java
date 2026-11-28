package com.shumi365.digital.auth.mapper;

import com.shumi365.digital.auth.domain.dto.AuthLogLoginDTO;
import com.shumi365.digital.auth.domain.dto.AuthUpdateLoginUserDTO;
import com.shumi365.digital.auth.domain.vo.LoginUser;
import org.apache.ibatis.annotations.Param;

/**
 * 登录鉴权Mapper
 */
public interface AuthMapper  {

    /**
     * 根据用户id查询
     * @param userId
     * @return
     */
    LoginUser findByUserId(@Param("userId") Long userId);

    /**
     * 根据用户名和用户类型查询
     * @param username
     * @param userType
     * @return
     */
    LoginUser findByUsername(@Param("username") String username, @Param("userType") Integer userType);

    /**
     * 根据手机号和用户类型查询
     * @param mobile
     * @param userType
     * @return
     */
    LoginUser findByMobile(@Param("mobile") String mobile, @Param("userType") Integer userType);

    /**
     * 根据邮箱和用户类型查询
     * @param email
     * @param userType
     * @return
     */
    LoginUser findByEmail(@Param("email") String email, @Param("userType") Integer userType);

    /**
     * 更新用户密码
     * @param userId
     * @param
     * @return
     */
    void updateUserPassword(@Param("userId") Long userId, @Param("password") String password);

    /**
     * 更新用户手机号
     * @param userId
     * @param
     * @return
     */
    void updateUserMobile(@Param("userId") Long userId, @Param("mobile") String mobile);

    /**
     * 更新登录用户
     * @param authUpdateLoginUserDTO
     */
    void updateLoginUser(AuthUpdateLoginUserDTO authUpdateLoginUserDTO);

    /**
     * 保存登录日志
     * @param authLogLoginDTO
     */
    void insertLogLogin(AuthLogLoginDTO authLogLoginDTO);
}
