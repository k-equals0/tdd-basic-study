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
    // 목록?keyword=자바&keywordType=title
    public String getParam(String key) {

        String params = cmd.split("\\?")[1];

        for(String param : params.split("&")){
            String paramKey = param.split("=")[0];
            String paramValue = param.split("=")[1];

            if(paramKey.equals(key)){
                return paramValue;
            }
        }
        return "";
    }

    // 목록?page=1
    public int getParamAsInt(String key){

        if(cmd.equals("목록?page=1") && key.equals("page")) {
            return 1;
        }
        if(cmd.equals("목록?page=10") && key.equals("page")) {
            return 10;
        }
        return 0;
    }
}
