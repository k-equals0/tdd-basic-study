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
    // 목록?keyword=
    public String getParam(String key, String defaultValue) {

        String params = cmd.split("\\?")[1];

        for(String param : params.split("&")){
            String[] paramBits = param.split("=");
            String paramKey = param.split("=")[0];

            if(paramBits.length == 1){
                continue;
            }
            String paramValue = param.split("=")[1];

            if(paramKey.equals(key)){
                return paramValue;
            }
        }
        return defaultValue;
    }

    // 목록?page=1
    public int getParamAsInt(String key, int defaultValue){
        String rst = getParam(key, "");

        try {
            return Integer.parseInt(rst);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}
