package com.iispl.staff;

@FunctionalInterface
interface Calculate{
	int sum(int x);
}

@FunctionalInterface
interface Multiply{
	int multiply(int x,int y);
}

@FunctionalInterface
interface SquareRoot{
	int root(int x);
}
@FunctionalInterface
interface MyConsumer<T> {
    void accept(T t,T... rest);
}

@FunctionalInterface
interface MultipleConsumer{
    void accept(Object...objects);
}

public class LambdaDemo{

	public static void main(String[] args) {
		
		Calculate c=(x)->x;
		System.out.println(c.sum(10));
		
		Multiply multi=(x,y)->x*y;
		System.out.println(multi.multiply(10,5));
		
		SquareRoot sr=(x)->x;
		System.out.println(sr.root(10*10));
		
		MyConsumer<String> print = (first, rest) -> {
            System.out.println(first);
            for (String r : rest) {
                System.out.println(r);
            }
        };

		print.accept("Hello,Laude");
		
		MultipleConsumer multiConsumer=(values)->{
			for (Object v : values) {
                System.out.println(v);
            }
		};
		
		multiConsumer.accept(1,"consumer",2,"consumer");

	}
}
