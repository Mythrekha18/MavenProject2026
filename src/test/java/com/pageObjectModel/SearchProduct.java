package com.pageObjectModel;

import com.base.Base_Class;
import com.interfaceElements.SearchProductInterfaceElements;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchProduct extends Base_Class implements SearchProductInterfaceElements {
    @FindBy(linkText = laptop_xpath)
    private static WebElement laptop;

    @FindBy(linkText = sonyLaptop_xpath)
    private static WebElement sonyLaptop;

    @FindBy(linkText = addToCart_xpath)
    private static WebElement cart;

    public SearchProduct() {
        PageFactory.initElements(driver,this);
    }
    public static void validSearch() throws InterruptedException {
        Thread.sleep(3000);
        click(laptop);
        Thread.sleep(3000);
        click(sonyLaptop);
        Thread.sleep(3000);
        click(cart);
        Thread.sleep(3000);
        alert("accept");

    }
}
