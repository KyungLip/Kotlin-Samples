package com.kylp.kotlin.samples.language

import android.util.Log
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

fun executeKotlinCode() {
    /**
     * 1.基本数据类型定义
     */
    val a: Int = 10
    val b: Int? = null
    val c: Byte = 1

    /**
     * 2.字符串
     */
    //多行字符串
    val multiLineStr = """ 
        Hello
            World
    """.trimIndent()//Indent锁进
    //字符串模版
    val strTemp = "Age is $a,${a * 2}"

    /**
     * 3.数组
     * 如果在对象类型数组中使用原生类型，那么会对性能产生影响，因为原生值都装箱成了对象。
     * 为了避免装箱开销，请改用原生类型数组。
     */
    //创建数组 arrayOf
    val ar = Array<Int>(1) { i -> i }
    val ar1 = Array<Int>(1) { 0 }
    val arr: Array<Int> = arrayOf(1, 2, 3)
    val arrNulls = arrayOfNulls<Int>(5)//返回的是一个Array<T?>可空类型的数组
    val emptyArr = emptyArray<Int>()
    //在数组中存储与原生类型，会被装箱，建议使用原生类型数组
    val arr1 = intArrayOf(1, 2, 3)
    loop1@ for (i in 1..2) {

    }
    loop2@ for (i in 1 until 3) {

    }
//    People("zhaqngsan",10)
    People("zhangsan", 10, "bj")

    println("Constructing the derived class(\"hello\", \"world\")")
    Derived("hello", "world")
    test()
}

open class People constructor(name: String, age: Int) {
    open val firstProperty = "kylp First property: $name".also(::println)
    val secondProperty = "kylp Second property: ${name.length}".also(::println)

    init {
        Log.i("kylp", "init1")
    }

    constructor(name: String, age: Int, address: String) : this(name, age) {
        Log.i("kylp", "constructor")
    }

    init {
        Log.i("kylp", "init2")
    }
    //执行顺序 init1->init2->constructor
}

class Child(name: String, age: Int) : People(name, age) {
    override var firstProperty: String = ""
        get() {
            return field
        }
        set(value) {
            field = value
        }
}

open class Base(val name: String) {

    init {
        Log.i("kylp", "Initializing a base class")
    }

    open val size: Int =
        name.length.also { Log.i("kylp", "Initializing size in the base class: $it") }
}

class Derived(
    name: String,
    val lastName: String,
) : Base(name.replaceFirstChar { it.uppercase() }
    .also { Log.i("kylp", "Argument for the base class: $it") }) {

    init {
        Log.i("kylp", "Initializing a derived class")
    }

    override val size: Int =
        (super.size + lastName.length).also {
            Log.i(
                "kylp",
                "Initializing size in the derived class: $it"
            )
        }
}


open class Animal {
    var name: String = "Animal"
    open fun eat() {

    }
}

fun interface AnimalAction {
    fun eat()
}

typealias Action = (i: Int) -> Unit

val a: Action = { it * 2 }

class A {
    internal val name = "A"
}

//扩展函数
fun Animal.say() {
}

fun Animal?.say(name: String) {

}

//扩展函数
fun <T> MutableList<T>.swap(index1: Int, index2: Int) {
    val tmp = this[index1] // “this”对应该列表
    this[index1] = this[index2]
    this[index2] = tmp

}

//扩展属性 没有将成员实际插入类中，没有幕后字段，只能通过getter,setter
val Animal.nameLen: Int
    get() {
        return name.length
    }


class BanSheng {
    companion object {
        const val name = "BanSheng"
        fun test() {

        }
    }
}
//伴生对象扩展

fun BanSheng.Companion.print() {///真伴生对象扩展，BanSheng.print()和BanSheng.Companion.print()可调用
    Log.i("kylp", "name is ${BanSheng.name}")
}

fun BanSheng.print2() {//不是对伴生对象的扩展，而是对类BanSheng扩展函数,需要通过创建对象使用,即：BanSheng().print2()
    Log.i("kylp", "name is ${BanSheng.name}")
}

//由于扩展没有实际的将成员插入类中，因此对扩展属性来说幕后字段是无效的。
// 这就是 为什么扩展属性不能有初始化器。他们的行为只能由显式提供的 getter/setter 定义。
val BanSheng.nameLen: Int
    get() {
        return BanSheng.name.length
    }

data class Bean(val name: String, val age: Int)
class Be(val name: String, val age: Int)

var Be.nameLen: Int
    get() {
        return name.length
    }
    set(value) {
        Log.i("kylp", "set nameLen")
    }

open class AA {

}

class BB : AA() {

}
//泛型：PECS (P(生产者)->Extend ,C(消费者)->Super)
//声明处型变
interface Fan<out T> {
    fun get(): T
//    fun set(t:T) 错误
}

fun goFan(bb: Fan<BB>) {
    val fan: Fan<AA> = bb
}

@JvmInline
value class Pe(val name: String) {

}

val map1: Map<String, String> = mapOf("name" to "zhangsan")
val map2: MutableMap<String, String> = mutableMapOf("age" to "zhangsan")

class AAAAAA {
    val name: String by map1
    var age: String by map2
}


class Func : () -> Int {
    override operator fun invoke(): Int {
        return 10
    }
}

fun test123() {
    val func = Func()
    func()
}

/**
 * Lambda表达式
 */

val sum: (Int, Int) -> Int = { a: Int, b: Int -> a + b }

fun sunExtend(idx1: Int, idx2: Int, sunMet: (Int, Int) -> Int): Int {
    return sunMet(idx1, idx2)
}


//匿名函数
val sun1 = fun(a: Int, b: Int): Int = a + b
val sun2 = fun(a: Int, b: Int): Int {
    return a + b
}

/**
 * 带有接受者的函数字面值,(感觉就是扩展函数)
 */
val sum3: Int.(Int) -> Int = { other -> this + other }

class HTML {
    fun body() {}
}

fun html(init: HTML.() -> Unit): HTML {
    val html = HTML() // 创建接收者对象
    return html
}

/**
 * inline,noinline,crossinline 作用
 */
inline fun inlineTest(a: Int, b: Int, met: (a: Int, b: Int) -> Int): Int {
    return met(a, b)
}

inline fun inlineTest1(a: Int, b: Int, noinline met: (a: Int, b: Int) -> Int): Int {
    return met(a, b)
}

inline fun inlineTest2(a: Int, b: Int, crossinline met: (a: Int, b: Int) -> Int): Int {
    run {
        met(a, b)
    }
    //属于间接调用函数类型，必须要添加crossinline,否则会报错
    GlobalScope.launch {
        met(1, 2)
    }
    //属于间接调用函数类型，必须要添加crossinline，否则会报错
    Runnable {
        met(1, 2)
    }
    return 1
}

fun inlineTest3(a: Int, b: Int, met: (a: Int, b: Int) -> Int): Int {
    return met(a, b)
}
//inline noline crossinline


/**
 * 操作符重载
 * +a  unaryPlus
 * -a  unaryMinus
 */
class APlus {
    var index: Int = 0

    /**
     * []获取
     */
    operator fun get(index: Int): Int {
        return index
    }

    /**
     * []赋值
     */
    operator fun set(index: Int, value: Int) {
        this.index = value
    }

    /**
     * +a
     */
    operator fun unaryPlus(): Int {
        return index
    }

    /**
     * -a
     */
    operator fun unaryMinus(): Int {
        return index
    }

    /**
     * !
     */
    operator fun not(): Boolean {
        return true
    }
}

class Point(var x: Int, var y: Int)

//一元操作符重载
operator fun Point.unaryMinus() = Point(-x, -y)

//递增，递减
operator fun Point.inc(): Point = Point(++x, ++y)
//二元操作符重载
//invoke

class AInvoke {
    operator fun invoke() {
        logger("invoke")
    }
}

/**
 * 空安全
 */
//相等性
//this表达式
//协程
/**
 * 注解
 * @Target
 * @Retention
 * @Repeatable
 * @MustBeDocumented
 */
@Target(AnnotationTarget.CLASS, AnnotationTarget.FUNCTION,AnnotationTarget.FIELD,AnnotationTarget.EXPRESSION,
    AnnotationTarget.PROPERTY,
    AnnotationTarget.VALUE_PARAMETER
)
@Retention(AnnotationRetention.SOURCE)
@MustBeDocumented
annotation class MyAnno{
    companion object{
        const val A=1
        const val B=2
    }
}
fun anno(@MyAnno a:Int){
    if(a==MyAnno.A){

    }
}
class AnnoTest{
    @MyAnno
    val name:String =""
}

/**
 * 解构声明
 */
//数据类天生支持解构
//普通类想要支持解构，必须实现componentN()函数
class Person1(val name:String,val age:Int){
    operator fun component1() = name
    operator fun component2() = age
}

//反射
fun test() {
    val aInvoke = AInvoke()
    aInvoke()
//    var point = Point(1, 2)//如果是val则无法使用++,--本质是创建新对象
//    logger(point.hashCode().toString())//
////    ++point//新对象
//    val point1 = ++point
//    logger(point.hashCode().toString())
////    point++//新对象
//    val point2 = point++
//    logger(point.hashCode().toString())
//
//    logger(point.x.toString() + "," + point.y.toString())
//    val aPlus = APlus()
//    aPlus[1]//[]操作符重载
//    val minPoint= -point
//    logger(minPoint.x.toString() + "," + minPoint.y.toString())
//    inlineTest(1, 2) { a, b ->
//        a + b
//        return
//    }
//    inlineTest1(1, 2) { a, b ->
//        a + b
////        return //noinline 不允许直接返回 Kotlin只允许在inline中使用return直接返回
//    }
//    inlineTest2(1, 2) { a, b ->
//        a + b
////        return //noinline 不允许直接返回 Kotlin只允许在inline中使用return直接返回
////    return@inlineTest2 a + b//支持
//
//    }
//
//    inlineTest3(1, 2) { a, b ->
//        val ret = a + b
////        return// 不允许直接返回 Kotlin只允许在inline中使用return直接返回
//        return@inlineTest3 ret //
//    }
//    html {
//        body() // 调用该接收者对象的函数
//    }
//    1.sum3(3)
//
//    sunExtend(1,2,fun(a:Int,b:Int):Int{
//        return a + b
//    })
//    val animal = Animal()
//    animal.say()
//    val list = mutableListOf(1, 2, 3)
//    list.swap(0, 1)
//    animal.nameLen
//    val bean = Bean("zhangsan", 10)
//    val (name, age) = bean//数据类支持解构
//    val be = Be("zhangsan", 10)
//    be.nameLen = 20
//    BanSheng.print()
//    val aaa = AAAAAA()
//    Log.i("kylp", aaa.name + "," + aaa.age)
//    map2.put("age", "AAA")
//    Log.i("kylp", aaa.name + "," + aaa.age)
//    aaa.age = "AAAAAA"
//    Log.i("kylp", aaa.name + "," + aaa.age)
//    Log.i("kylp", aaa.name + "," + map2.get("age"))
//    val ret1 = sum(1, 2)
//    val ret2 = sum.invoke(1, 2)
//    val ret3 = sunExtend(1, 2, { a: Int, b: Int -> a + b })
//    val ret4 = sunExtend(1, 2) { a, b ->
//        a + b
//    }
//
//    logger("$ret1,$ret2")
}

fun logger(msg: String) {
    Log.i("kylp", msg)
}