package com.shumi365.digital.auth.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.auth.domain.dto.FaceAuthenticationDTO;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.utils.ResultUtil;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Slf4j
@RestController
@Tag(name = "人脸认证接口")
@RequestMapping("/auth/face")
public class AuthFaceController {

    @Operation(summary = "人脸识别实名认证")
    @PostMapping("/authentication")
    @ResponseBody
    public Result<Void> faceAuthentication(@RequestBody @Valid FaceAuthenticationDTO faceAuthenticationDTO) {
        return ResultUtil.success("成功");
    }
}
