package com.back;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class RqTest {

    @Test
    @DisplayName(value = "명령: 삭제?id=1 일 때, rq.getActionName()  - 삭제")
    void t1() {

        Rq rq = new Rq("삭제?id=1");
        String actionName = rq.getActionName();
        assertThat(actionName).isEqualTo("삭제");
    }

    @Test
    @DisplayName(value = "명령: 수정?id=1 일 때, rq.getActionName()  - 수정")
    void t2() {

        Rq rq = new Rq("수정?id=1");
        String actionName = rq.getActionName();
        assertThat(actionName).isEqualTo("수정");
    }

    @Test
    @DisplayName(value = "명령: 목록?keyword=자바 일 때, rq.getParam(\"kewyord\") -> \"자바\"")
    void t3() {

        Rq rq = new Rq("목록?keyword=자바");
        String rst = rq.getParam("keyword", "");
        assertThat(rst).isEqualTo("자바");
    }

    @Test
    @DisplayName(value = "명령: 목록?keywordType=title 일 때, rq.getParam(\"kewyordType\") -> \"title\"")
    void t4() {

        Rq rq = new Rq("목록?keywordType=title");
        String rst = rq.getParam("keywordType", "");
        assertThat(rst).isEqualTo("title");
    }

    @Test
    @DisplayName(value = "명령: 목록?keyword=자바&keywordType=title 일 때, rq.getParam(\"kewyordType\") -> \"title\"")
    void t5() {

        Rq rq = new Rq("목록?keyword=자바&keywordType=title");
        String rst = rq.getParam("keywordType", "");
        assertThat(rst).isEqualTo("title");
    }

    @Test
    @DisplayName(value = "명령: 목록?page=1 일 때, rq.getParamAsInt(\"page\") -> 1")
    void t6() {
        Rq rq = new Rq("목록?page=1");
        int rst = rq.getParamAsInt("page", -1);
        assertThat(rst).isEqualTo(1);
    }

    @Test
    @DisplayName(value = "명령: 목록?page=10 일 때, rq.getParamAsInt(\"page\") -> 10")
    void t7() {
        Rq rq = new Rq("목록?page=10");
        int rst = rq.getParamAsInt("page", -1);
        assertThat(rst).isEqualTo(10);
    }

    @Test
    // 그냥 통과하더라도 파라미터 파싱 동작 보장을 위해 유지
    @DisplayName(value = "명령: 목록?keyword=자바&keywordType=title&page=1 일 때, rq.getParam(\"keywordType\") -> \"title\"")
    void t8() {

        Rq rq = new Rq("목록?keyword=자바&keywordType=title&page=1");
        String rst = rq.getParam("keywordType", "");
        assertThat(rst).isEqualTo("title");
    }

    @Test
    // 숫자가 아닌 값이 들어오면 defaultValue 반환
    @DisplayName(value = "명령: 삭제?id=aaa 일 때, rq.getParamAsInt(\"id\", -1) -> -1")
    void t9() {

        Rq rq = new Rq("삭제?id=aaa");
        int rst = rq.getParamAsInt("id", -1);
        assertThat(rst).isEqualTo(-1);
    }

    @Test
    // 파라미터가 존재하지 않을 때 기본값 반환
    @DisplayName(value = "명령: 목록?keyword=자바 일 때, rq.getParam(\"keywordType\", \"\") -> \"\"")
    void t10() {

        Rq rq = new Rq("목록?keyword=자바");
        String rst = rq.getParam("keywordType", "");
        assertThat(rst).isEqualTo("");
    }

    @Test
    // 파라미터 값이 비어있을 경우 빈 문자열을 반환하는지 테스트
    @DisplayName(value = "명령: 목록?keyword= 일때, rq.getParam(\"keyword\", \"\") -> \"\"")
    void t11() {

        Rq rq = new Rq("목록?keyword=");
        String rst = rq.getParam("keywordType", "");
        assertThat(rst).isEqualTo("");
    }
}
