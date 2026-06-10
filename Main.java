/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week5_Stack;

import java.util.Scanner;
import java.util.Stack;

/**
 *
 * @author GIGABYTE
 */
public class Main {

    public static void main(String[] args) {
        //Khởi tạo ngăn xếp có kích thước tối đa 5 phần tử
        MyStack ms = new MyStack(5);
        ms.push(new Node(5));
        ms.push(new Node(4));
        ms.push(new Node(7));
        ms.push(new Node(9));
        ms.push(new Node(8));
        ms.print();
        ms.push(new Node(6));
        ms.pop();
        ms.pop();
        ms.print();
        
        //Sử dụng collection có sẵn trong Java
        Stack<String> stack = new Stack<String>();
        stack.push("An");
        stack.push("Lâm");
        stack.push("Minh");
        
        //Nhập vào 1 số hệ thập phân, hiển thị số đó ở dạng nhị phân
        System.out.print("Enter a number: ");
        Scanner sc = new Scanner (System.in);
        MyStack math = new MyStack(67);
        int n = sc.nextInt();
        while(n > 0){
        math.push(new Node(n%2));
        n = n/2;
        }
        while(!math.isEmpty()){
        Node x = math.pop();
            System.out.println(x.data + " ");
        }
        System.out.print("");
    }
}
