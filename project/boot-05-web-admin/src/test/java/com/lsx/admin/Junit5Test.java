package com.lsx.admin;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

/**
 * @Author:lsx
 * @Date:2025/10/19
 * @Description:boot-05-web-admin
 */
//@SpringBootTest//加了此注解才能整合SpringBoot的功能，而里面恰好是有
@DisplayName("测试Junit5类")
public class Junit5Test {

    /**
     * 断言：前面断言失败，后面的代码都不会执行
     */
    @Test
    @DisplayName("测试简单断言")
    void testSimpleAssertions() {
        int sum = sum(2, 3);
        assertEquals(5,sum,"要求必须是5");
        Object obj1 = new Object();
        Object obj2 = new Object();
        assertSame(obj1, obj2, "两个对象不一样");
    }
    int sum(int i,int j) {
        return i + j;
    }

    @Test
    @DisplayName("测试数组断言")
    void testArrayAssertions() {
        Assertions.assertArrayEquals(new int[]{1,2},new int[]{2,1},"数组元素不一样");
    }

    @Test
    @DisplayName("测试组合断言")
    void testAllAssertions() {
        //必须满足所有断言
        Assertions.assertAll("第一组条件" ,
                () -> Assertions.assertTrue(true) ,//lambda表达式
                () -> Assertions.assertNull(null));
    }

    @Test
    @DisplayName("异常断言")
    void testExceptionAssertions() {
        Assertions.assertThrows(ArithmeticException.class, () -> {
            int i = 10 / 1;
        }, "业务逻辑居然正确运行了！");
    }

    @Test
    @DisplayName("测试快速失败")
    void testFail() {
        Assertions.fail("测试提前结束");
        System.out.println("end");
    }

    @Test
    @DisplayName("测试前置条件")
    void testAssumptions() {
        Assumptions.assumeTrue(false, "为true才能正常执行，当前为false，开始退出。");
        System.out.println("end");
    }

    @Test
    @DisplayName("测试displayName注解")
    public void testDisplayName() {
        System.out.println(1);
    }

    @Test
    //@Disabled //表示该测试方法被忽略
    public void test2() {
        System.out.println(2);
    }

    @BeforeEach
    @DisplayName("测试beforeEach注解")
    public void testBeforeEach() {
        System.out.println("每一个开始前");
    }

    @AfterEach
    @DisplayName("测试afterEach注解")
    public void testAfterEach() {
        System.out.println("每一个开始后");
    }

    @BeforeAll
    @DisplayName("测试beforeAll注解")
    public static void testBeforeAll() {
        System.out.println("所有开始之前");
    }

    @AfterAll
    @DisplayName("测试afterAll注解")
    public static void testAfterAll() {
        System.out.println("所有结束之后");
    }

}
