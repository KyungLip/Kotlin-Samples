package com.kylp.kotlin.samples.language;

// fun inlineTest(a: Int, b: Int, met: (a: Int, b: Int) -> Int): Int {
//    return met(a, b)
//}
public class AAA {
    class A{

    }
    class B extends A{

    }
    interface  C<T>{

    }
    public void test(){
        C<? super B> a= new C<A>(){

        };
    }
}
