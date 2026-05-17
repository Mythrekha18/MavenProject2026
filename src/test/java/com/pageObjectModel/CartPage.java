package com.pageObjectModel;

import com.base.Base_Class;
import com.interfaceElements.CartInterfaceElements;
import com.pageObjectManager.PageObjectManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage extends Base_Class implements CartInterfaceElements {
    @FindBy(xpath = addcart_xpath)
    private static WebElement addcart;
    @FindBy(xpath = button_xpath)
    private static WebElement order;
    @FindBy(xpath = name_xpath)
    private static WebElement name;
    @FindBy(xpath =country_xpath)
    private static WebElement country;
    @FindBy(xpath = city_xpath)
    private static WebElement city;
    @FindBy(xpath = card_xpath)
    private static WebElement card;
    @FindBy(xpath = month_xpath)
    private static WebElement month;
    @FindBy(xpath = year_xpath)
    private static WebElement year;
    @FindBy(xpath = purchase_xpath)
    private static WebElement purchase;

    public CartPage() {
        PageFactory.initElements(driver,this);
    }
    public static void validCart() throws InterruptedException {
        click(addcart);
        click(order);
        sendKeys(name, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("name"));
        sendKeys(country,PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("country"));
        sendKeys(city,PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("city"));
        sendKeys(card,PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("creditcard"));
        sendKeys(month,PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("month"));
        sendKeys(year,PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("year"));
        Thread.sleep(3000);
        click(purchase);
    }







}
