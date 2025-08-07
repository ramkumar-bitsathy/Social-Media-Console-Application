package org.example.utils;

import org.example.controller.CategoryController;
import org.example.model.Post;

import java.util.List;

public class UtilMethods {
    // for printing
    public static void printListWithSerialNumber(List<String> list){
        int serialNumber = 1;
        for(String item:list){
            System.out.println((serialNumber++)+" "+item);
        }
    }

    public static void printPostList(List<Post> postList){
        System.out.println("===============================================");
        for(Post post:postList){
            System.out.println("Post Id:"+ post.getPostId()+"       "+"Category :"+ CategoryController.getCategoryName(post.getCategoryId()));
            System.out.println("Post: "+ post.getContent());
            System.out.println("Created At: "+ post.getCreatedAt());
            System.out.println("-------------------------------------------------");
        }
    }
}
