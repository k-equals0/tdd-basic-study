package com.back;

public class Rq {

    private String cmd;

    public Rq(String cmd) {
        this.cmd = cmd;
    }

    // 수정?queryString
    // queryString을 제외한 명령어 반환
    public String getActionName() {
        return cmd.split("\\?")[0];
    }

    // 목록?keyword=자바
    // 목록?keywordType=title
    public String getParam(String key) {

        String param = cmd.split("\\?")[1];
        String paramKey = param.split("=")[0];
        String paramValue = param.split("=")[1];

        if(paramKey.equals(key)){
            return paramValue;
        }
        return "";
    }
}
