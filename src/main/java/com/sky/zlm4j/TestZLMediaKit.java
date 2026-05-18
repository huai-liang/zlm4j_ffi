//package com.sky.zlm4j;
//
//
//import com.sky.zlm4j.callback.BaseCallback;
//import com.sky.zlm4j.callback.adapter.AdapterStreamChangeCallback;
//import com.sky.zlm4j.structure.MK_MEDIA_SOURCE;
//
//import java.lang.foreign.Arena;
//import java.lang.foreign.MemorySegment;
//
//public class TestZLMediaKit {
//
//    public static void main(String[] args) throws Exception {
//        // 测试1：正常的适配器（您的代码）
//        BaseCallback callback1 = new AdapterStreamChangeCallback() {
//            @Override
//            public void onStreamChange(int regist, MK_MEDIA_SOURCE sender) {
//            }
//        };
//
//        Class<?>[] interfaces1 = callback1.getClass().getInterfaces();
//        System.out.println("接口数量: " + interfaces1.length);  // 输出: 1
//        System.out.println("接口名称: " + interfaces1[0].getName()); // 输出: IMKStreamChangeCallBack
//
//    }
//}