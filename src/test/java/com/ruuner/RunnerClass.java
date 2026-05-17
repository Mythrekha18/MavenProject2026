package com.ruuner;

import com.base.Base_Class;
import com.pageObjectManager.PageObjectManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class RunnerClass extends Base_Class {
    public static void main(String[] args) throws InterruptedException {

  launchBrowser(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("browser"));
  launchUrl(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("url"));
  PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
  PageObjectManager.getPageObjectManager().getSearchProduct().validSearch();
  PageObjectManager.getPageObjectManager().getSearchProduct().validSearch();





    }




}
