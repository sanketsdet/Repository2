package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import demo.TestCases;

import java.text.NumberFormat;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    // public void waitForElement(WebDriver driver, By locator){
    // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    // wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    // }

    public static void enterTextWrapper(WebDriver driver, By locator, String textToEnter) {
        System.out.println("Entering Text");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            WebElement inputBox = driver.findElement(locator);
            inputBox.clear();
            inputBox.sendKeys(textToEnter);
            inputBox.sendKeys(Keys.ENTER);
        } catch (Exception e) {
            System.out.println("Exception in enterTextWrapper: " + e.getMessage());
        }
    }

    public static void clickElementWrapper(WebDriver driver, By locator) {
        System.out.println("Clicking Element");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(locator));
            WebElement element = driver.findElement(locator);
            element.click();
        } catch (Exception e) {
            System.out.println("Exception in clickElementWrapper: " + e.getMessage());
        }
    }

    public static Boolean searchStarRatingAndPrintCount(WebDriver driver, By locator, Double starRating) {
        System.out.println("Searching Star Ratings and Print Count");
        try {
            List<WebElement> productRatingsElements = driver.findElements(locator);
            int count = 0;
            for (WebElement ratingElement : productRatingsElements) {
                Double rating = Double.parseDouble(ratingElement.getText().trim());
                if (rating <= starRating) {
                    count++;
                }
            }
            System.out.println("Number of products with rating less than or equal to " + starRating + ": " + count);
            return true;
        } catch (Exception e) {
            System.out.println("Exception in searchStarRatingAndPrintCount: " + e.getMessage());
            return false;
        }
    }  

    public static Boolean printTitleAndDiscountIphone(WebDriver driver, By titleLocator, int discount) {
        System.out.println("Printing Title and Discount of iPhones");
        try {
            HashMap<String, String> iphoneDetails = new HashMap<String, String>();  //title and discount percentage.
            List<WebElement> discountPercentListElements = driver.findElements(titleLocator);
            for (WebElement productRow : discountPercentListElements) {
                String discountPercent = productRow.getText().trim();
                int discountValue = Integer.parseInt(discountPercent.replaceAll("[^\\d]", ""));
                if (discountValue > discount) {
                    String iphoneTitle = productRow.findElement(By.xpath("./../../../../..//div[@class='KzDlHZ']"))
                            .getText().trim();
                    iphoneDetails.put(discountPercent, iphoneTitle);
                }
            }
            for (Map.Entry<String, String> iphoneTitleDiscounts : iphoneDetails.entrySet()) {
                System.out.println("iPhone discount percentage: " + iphoneTitleDiscounts.getKey() + " iPhone Title: "
                        + iphoneTitleDiscounts.getValue());
            }
            return true;
        } catch (Exception e) {
            System.out.println("Exception in printTitleAndDiscountIphone");
            e.printStackTrace();
            return false;
        }
    }

    public static Boolean printTitleAndImageUrlOfCoffeeMug(WebDriver driver, By locator) {
        System.out.println("Printing Title and Image URL of Coffee Mugs");
        try {
            List<WebElement> userReviewElements = driver.findElements(locator);   
            Set<Integer> userReviewSet = new HashSet<Integer>();   //We will store unique number of rating.
            for (WebElement reviewElement : userReviewElements) {
                int userReview = Integer.parseInt(reviewElement.getText().replaceAll("[^\\d]", ""));
                userReviewSet.add(userReview);
            }
            List<Integer> userReviewCountList = new ArrayList<>(userReviewSet);  //Set into List
            Collections.sort(userReviewCountList, Collections.reverseOrder());   //sorting into descending order
            System.out.println(userReviewCountList);
            NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);    //add a comma
            LinkedHashMap<String, String> productDetailsMap = new LinkedHashMap<String, String>();
            for (int i = 0; i < 5; i++) {
                String formattedUserReviewCount = "(" + numberFormat.format(userReviewCountList.get(i)) + ")";
                String productTitle = driver.findElement(By.xpath("//div[@class='slAVV4']//span[contains(text(),'"
                        + formattedUserReviewCount + "')]/../../a[@class='wjcEIp']")).getText().trim();         //titleText
                String productImageUrl = driver.findElement(By.xpath("//div[@class='slAVV4']//span[contains(text(),'"
                        + formattedUserReviewCount + "')]/../..//img[@class='DByuf4']")).getAttribute("src");
                String highTestReviewCountAndProductTitle = String.valueOf(i + 1) + "higest review count: "
                        + formattedUserReviewCount + " Product Title: " + productTitle;
                productDetailsMap.put(highTestReviewCountAndProductTitle, productImageUrl);
            }
            //print title and image url of coffee mug
            for (Map.Entry<String, String> productDetails : productDetailsMap.entrySet()) {
                System.out.println(productDetails.getKey() + " Product Image URL: " + productDetails.getValue());
            }
            return true;
        } catch (Exception e) {
            System.out.println("Exception in printTitleAndImageUrlOfCoffeeMug");
            e.printStackTrace();
            return false;

        }
    }

}
