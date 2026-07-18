package com.example;

import static com.diogonunes.jcolor.Ansi.colorize;
import static com.diogonunes.jcolor.Attribute.*;

public class App 
{
    public static void main( String[] args )
    {
        String appName = System.getProperty("app.name");
        String appVersion = System.getProperty("app.version");
        System.out.println("App Name: " + appName);
        System.out.println("App Version: " + appVersion);
        System.out.println(colorize("Hello, Red World!", RED_TEXT()));

        System.out.println(colorize("Green on Blue", GREEN_TEXT(), BLUE_BACK()));

        
        System.out.println(colorize("Bold Yellow Italic", YELLOW_TEXT(), BOLD(), ITALIC()));
        System.out.println( "Hello World!" );
    }
}
