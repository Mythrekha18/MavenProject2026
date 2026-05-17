package com.pageObjectManager;

import com.pageObjectModel.CartPage;
import com.pageObjectModel.LoginPage;
import com.pageObjectModel.SearchProduct;
import com.utility.FileReaderManager;

public class PageObjectManager {

    private LoginPage loginPage;
    private FileReaderManager fileReader;
    private static PageObjectManager pageObjectManager;
    private SearchProduct searchProduct;
    private CartPage cartPage;

    public LoginPage getLoginPage(){
        if(loginPage == null){
            loginPage = new LoginPage();
        }
        return loginPage;
    }
    public SearchProduct getSearchProduct(){
        if(searchProduct == null){
            searchProduct = new SearchProduct();
        }
        return searchProduct;
    }
    public FileReaderManager getFileReader(){
        if(fileReader == null){
            fileReader = new FileReaderManager();
        }
        return fileReader;
    }
    public static PageObjectManager getPageObjectManager(){
        if(pageObjectManager == null){
            pageObjectManager = new PageObjectManager();
        }
        return pageObjectManager;
    }
    public CartPage getCartPage(){
        if(cartPage == null){
            cartPage = new CartPage();
        }
        return cartPage;
    }
}
