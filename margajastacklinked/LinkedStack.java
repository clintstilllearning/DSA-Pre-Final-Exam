/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package margajastacklinked;

/**
 *
 * @author User
 */
public class LinkedStack {
    Node top;
    
    public LinkedStack(){
        top = null;
        
    }
    public void push(Student student){
        Node newNode = new Node(student);
        if (top == null);
        newNode.next = top;
        top = newNode;
    }
    public Student pop(){
        if (isEmpty()){
            System.out.println("Error: Stack is Empty!");
            return null;
        }
        Student card = (Student) top.data;
        top = top.next;
        return card;
    }
    public Student peek(){
        if (!isEmpty()){
            return null;
        }
        return (Student) top.data;
    }
    private boolean isEmpty(){
        return top == null;
    }
    public void showElements(){
        Node curr = top;
        System.out.println(curr.data);
        curr = curr.next;
    }
}


