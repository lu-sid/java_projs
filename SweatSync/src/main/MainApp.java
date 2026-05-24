package main;

import ui.LoginFrame;
import com.formdev.flatlaf.intellijthemes.FlatDraculaIJTheme;

public class MainApp {

    public static void main(String[] args) {

        FlatDraculaIJTheme.setup();

        new LoginFrame();
    }
}