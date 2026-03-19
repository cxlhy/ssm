package com.atguigu.rest.crud.common;


import com.atguigu.rest.crud.bean.Employee;
//import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

//@JsonPropertyOrder({"code", "msg", "data"})//作用：改JSON 字段输出顺序
@Data
public class R<T> {
    private Integer code;
    private String msg;
    private T data;


    public static<T> R<T> ok(T data) {
        R<T> tr = new R<>();
        tr.setCode(200);
        tr.setMsg("ok");
        tr.setData(data);
        return tr;
    }
    public static R ok() {
        R tr = new R<>();
        tr.setCode(200);
        tr.setMsg("ok");
        return tr;
    }
    public static R error() {
        R tr = new R<>();
        tr.setCode(500);
        tr.setMsg("error");
        return tr;
    }

    public static R error(Integer code ,String msg) {
        R tr = new R<>();
        tr.setCode(code);
        tr.setMsg(msg);
        return tr;
    }

    public static R error(Integer code,String msg,Object data) {
        R tr = new R<>();
        tr.setCode(code);
        tr.setMsg(msg);
        tr.setData(data);
        return tr;
    }
}


