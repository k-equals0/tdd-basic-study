package com.back;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AppTest {

    @Test
    @DisplayName("1 + 2 = 3")
    void t1() {
        App app = new App();
        // Mac : Option + Enter로 메소드 생성
        int rst = app.plus(1, 2);

        // Mac : Option + Enter로 import 추가
        // rst가 3인지 자동으로 검증
        assertThat(rst).isEqualTo(3);
    }

    @Test
    @DisplayName("10 + 20 = 30")
    void t2() {
        App app = new App();
        int rst = app.plus(10, 20);

        assertThat(rst).isEqualTo(30);
    }
}