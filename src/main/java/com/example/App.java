package com.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class App {

    public static void main(String[] args) {

        ChromeOptions op = new ChromeOptions();

        op.addArguments("--headless");
        op.addArguments("--no-sandbox");

        WebDriver d = new ChromeDriver(op);

        d.get("https://www.google.com");

        System.out.println(d.getTitle());

        d.quit();
    }
}
