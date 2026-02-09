class Main {
    public static void main(String[] args){
        int number = 8;
        // int８に対して７をかける
        number = number * 7;
        
        System.out.println(number);
        // １だけを足す場合は、下のように短縮できる
        number ++;
        // 以下足した数を出力
        System.out.println(number);
        // 今度は上記出力から１を引く短縮形
        number --;
        
        System.out.println(number);
        
        int number1 = 7;
        int number2 = 3;

        // 整数の割算
        System.out.println(7 / 2);
        // 小数点double型同士の割り算
        System.out.println(8.0 / 2.0);
        // double型と整数の割り算の場合は、double型に変換される
        System.out.println(7 / 2.0);

        // 
        System.out.println("今日は" + number + "です。");

        // double型に強制型変換(キャスト)
        System.out.println((double)number1 / number2);

        // 真偽値　真は「true」偽は「false」
        System.out.println(true);
    
        // 「false」を用いて、「偽」を表す真偽値を出力
        System.out.println(false);
    
        // 「==」は比較、等しければtrue、等しくなれければfalse
        System.out.println(12 / 4 == 3);
    
        // 「!=」は逆で、等しければfalse、等しくなければtrue
        System.out.println(12 / 4 != 3);
    
        // 変数を定義し、値を比較した結果を代入
        boolean bool = 3 * 9 ==27;

        System.out.println(bool);

        // 「4 + 2」と「6」を比較し、falseとなるようにしてください
        System.out.println(4 + 2 > 6);
    
        // 「4 + 2」と「6」を比較し、trueとなるようにしてください
        System.out.println(4 + 2 <= 6);

        // 比較演算子「大小比較」
        // X < Y yの方が大きい時true
        // X <= Y yの方が大きい時、または等しい時
        // X > Y yの方が小さい時true
        // X >= Y yの方が小さい時、または等しい時true
        System.out.println(4 + 2 > 6);
        System.out.println(4 + 2 >= 6);
        System.out.println(8 / 4 < 2);
        System.out.println(8 / 4 <= 2);

        // 論理演算子「かつ」「または」「でない」
        // trueと出力されるようにしてください
        System.out.println(true || false);
    
        // falseと出力されるようにしてください
        System.out.println(false && true);
    
        // 「8 < 5」かつ「3 >= 2」の結果を出力してください
        System.out.println(8 < 5 && 3 >= 2);
    
        // 「8 < 5」または「3 >= 2」の結果を出力してください
        System.out.println(8 < 5 || 3 >= 2);
    
        // 「8 < 5」でない、の結果を出力してください
        System.out.println(!(8 <5));

        // if構文
        // 条件式に直接trueをいれてください
        if (true) { 
            System.out.println("条件式がtrueのため、出力されます");
        }
    
        // 条件式に直接falseをいれてください
        if (false) {
            System.out.println("条件式がfalseのため、出力されません");
        }
    
        int x = 5;
        // if文を用いて、変数xが2より大きいとき「xは2より大きい」と出力してください
        if (x > 2) {
            System.out.println("xは2より大きい");
        }
    
        // if文を用いて、変数xが8より大きいとき「xは8より大きい」と出力してください
        if (x > 8) {
        System.out.println("xは8より大きい");
        }

    }
}