package com.gift.cloudpicturebackend;

import com.gift.cloudpicturebackend.exception.BusinessException;
import com.gift.cloudpicturebackend.exception.ErrorCode;
import com.gift.cloudpicturebackend.exception.ThrowUtils;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ExceptionTest {

    @Test
    public void test1() {
           ThrowUtils.throwIf(true, ErrorCode.NOT_LOGIN_ERROR);
    }



}
