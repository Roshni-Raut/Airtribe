package DesignPattern;

import org.w3c.dom.Text;

import DesignPattern.AbstractFactory.Button;
import DesignPattern.AbstractFactory.CheckBox;
import DesignPattern.AbstractFactory.MacButton;
import DesignPattern.AbstractFactory.MacCheckBox;
import DesignPattern.AbstractFactory.MacTextField;
import DesignPattern.AbstractFactory.TextFlied;
import DesignPattern.AbstractFactory.UIFactory;

public class AbstractFactory {

    interface Button {
        public void render();

        public void onClick();
    }

    interface CheckBox {
        public void render();

        public void toggle();
    }

    interface TextFlied {
        public void render();

        public void onInput();
    }

    // -------------- Concrete product for mac os -----------------
    class MacButton implements Button {
        public void render() { System.out.println(" [Mac OS] button rendering "); }
        public void onClick() { System.out.println(" [Mac OS] onClick Mac button "); }
    }

    class MacCheckBox implements CheckBox {
        public void render() { System.out.println(" [Mac OS] checkbox rendering "); }
        public void toggle() { System.out.println(" [Mac OS] toggle "); }
    }

    class MacTextField implements TextFlied {
        public void render() { System.out.println(" [Mac OS] TextField rendering "); }
        public void onInput() { System.out.println(" [Mac OS] on input "); }
    }

    // -------------- Concrete product for windows os -----------------
    class WinButton implements Button {
        public void render() { System.out.println(" [Windows OS] button rendering "); }
        public void onClick() { System.out.println(" [Windows OS] onClick Mac button "); }
    }

    class WinCheckBox implements CheckBox {
        public void render() { System.out.println(" [Windows OS] checkbox rendering "); }
        public void toggle() { System.out.println(" [Windows OS] toggle "); }
    }

    class WinTextField implements TextFlied {
        public void render() { System.out.println(" [Windows OS] TextField rendering "); }
        public void onInput() { System.out.println(" [Windows OS] on input "); }
    }

    // -------------- Concrete product for LInux of -----------------
    class LinuxButton implements Button {
        public void render() { System.out.println(" [Linux OS] button rendering "); }
        public void onClick() { System.out.println(" [Linux OS] onClick Mac button "); }
    }

    class LinuxCheckBox implements CheckBox {
        public void render() { System.out.println(" [Linux OS] checkbox rendering "); }
        public void toggle() { System.out.println(" [Linux OS] toggle "); }
    }

    class LinuxTextField implements TextFlied {
        public void render() { System.out.println(" [Linux OS] TextField rendering "); }
        public void onInput() { System.out.println(" [Linux OS] on input "); }
    }


    // ---------- Abstract Factory -------------
    interface UIFactory {
        Button createButton();
        CheckBox createCheckBox();
        TextFlied createTextFlied();
    }

    // --------- Concrete Factory -----------
    class MacUIFactory implements UIFactory {
        public Button createButton() { return new MacButton();}
        public CheckBox createCheckBox() { return new MacCheckBox();}
        public TextFlied createTextFlied() {return new MacTextField();}
    }

    class WindUIFactory implements UIFactory {
        public Button createButton() { return new WinButton();}
        public CheckBox createCheckBox() { return new WinCheckBox();}
        public TextFlied createTextFlied() {return new WinTextField();}
    }

    class LinuxUIFactory implements UIFactory {
        public Button createButton() { return new LinuxButton();}
        public CheckBox createCheckBox() { return new LinuxCheckBox();}
        public TextFlied createTextFlied() {return new LinuxTextField();}
    }


    // Depends only on UIFactory and the abstract product interfaces
    // It has no idea whether it is working with mac or windows
    class LoginForm{
        private final Button button;
        private final CheckBox checkbox;
        private final TextFlied textflied; 

        LoginForm(UIFactory uifactory){
            this.button = uifactory.createButton();
            this.checkbox = uifactory.createCheckBox();
            this.textflied = uifactory.createTextFlied();
        }
    }

    // -------- Factory provider, chooses factory based on os --------
    static UIFactory getFactory(String os) {
        return switch (os){
            case "windows" ->  new WindUIFactory();
            case "mac" -> return new MacUIFactory();
            case "linux" -> return new LinuxUIFactory();
            default -> throw new IllegalArgumentException("Unknown operating system: "+os);
        };
    }
}
