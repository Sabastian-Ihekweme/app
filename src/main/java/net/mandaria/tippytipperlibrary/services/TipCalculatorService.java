package net.mandaria.tippytipperlibrary.services;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class TipCalculatorService {
    private String billEntry = XmlPullParser.NO_NAMESPACE;
    private double billAmount = 0.0d;
    private double billAmountBeforeTax = 0.0d;
    private double taxAmount = 0.0d;
    private double tipAmount = 0.0d;
    private double tipAmountBeforeRounded = 0.0d;
    private double totalAmount = 0.0d;
    private double totalAmountBeforeRounded = 0.0d;
    private double tipPercentage = 0.15d;
    private double taxPercentage = 0.0d;
    private double splitBillAmount = 0.0d;
    private double splitTaxAmount = 0.0d;
    private double splitTipAmount = 0.0d;
    private double splittotalAmount = 0.0d;
    private double splitAdjustment = 0.0d;
    private int numberOfPeople = 2;
    NumberFormat nf = NumberFormat.getCurrencyInstance();

    public String getBillAmount() {
        return this.nf.format(this.billAmount);
    }

    public String getTipAmount() {
        return this.nf.format(this.tipAmount);
    }

    public String getTotalAmount() {
        return this.nf.format(this.totalAmount);
    }

    public String getTaxAmount() {
        return this.nf.format(this.taxAmount);
    }

    public String getSplitBillAmount() {
        return this.nf.format(this.splitBillAmount);
    }

    public String getSplitTaxAmount() {
        return this.nf.format(this.splitTaxAmount);
    }

    public String getSplitTipAmount() {
        return this.nf.format(this.splitTipAmount);
    }

    public String getSplitAdjustment() {
        return this.nf.format(this.splitAdjustment);
    }

    public String getSplitTotalAmount() {
        return this.nf.format(this.splittotalAmount);
    }

    public String getTipPercentage() {
        double percent = this.tipPercentage * 100.0d;
        DecimalFormat dec = new DecimalFormat("0.0");
        return String.valueOf(dec.format(percent)) + "%";
    }

    public String getTaxPercentage() {
        double percent = this.taxPercentage * 100.0d;
        DecimalFormat dec = new DecimalFormat("0.0##");
        return String.valueOf(dec.format(percent)) + "%";
    }

    public double getTipPercentageAsDouble() {
        double percent = this.tipPercentage * 100.0d;
        return percent;
    }

    public int getNumberOfPeople() {
        return this.numberOfPeople;
    }

    public int getTipPercentageRounded() {
        int percent = (int) Math.round(this.tipPercentage * 100.0d);
        return percent;
    }

    public void setTipPercentage(double percent) {
        this.tipPercentage = percent;
    }

    public void setTaxPercentage(double percent) {
        this.taxPercentage = percent;
    }

    public void refreshBillAmount() {
        double amount;
        try {
            amount = Double.valueOf(this.billEntry).doubleValue();
        } catch (Exception e) {
            amount = 0.0d;
        }
        this.billAmount = amount / 100.0d;
        this.billAmountBeforeTax = this.billAmount;
    }

    public void appendNumberToBillAmount(String number) {
        if (this.billEntry.length() < 15) {
            this.billEntry = String.valueOf(this.billEntry) + number;
        }
        double amount = Double.valueOf(this.billEntry).doubleValue();
        this.billAmount = amount / 100.0d;
        this.billAmountBeforeTax = this.billAmount;
    }

    public void removeEndNumberFromBillAmount() {
        if (this.billEntry.length() > 1) {
            this.billEntry = this.billEntry.substring(0, this.billEntry.length() - 1);
            double amount = Double.valueOf(this.billEntry).doubleValue();
            this.billAmount = amount / 100.0d;
        } else {
            this.billEntry = XmlPullParser.NO_NAMESPACE;
            this.billAmount = 0.0d;
        }
        this.billAmountBeforeTax = this.billAmount;
    }

    public void clearBillAmount() {
        this.billEntry = XmlPullParser.NO_NAMESPACE;
        this.billAmount = 0.0d;
        this.billAmountBeforeTax = this.billAmount;
    }

    public void calculateTip() {
        if (this.taxPercentage > 0.0d) {
            this.billAmount = this.billAmountBeforeTax;
            double bill_amount = this.billAmount / (1.0d + this.taxPercentage);
            double bill_amount_rounded = Math.round(100.0d * bill_amount) / 100.0d;
            this.billAmount = bill_amount_rounded;
            double tax_amount = bill_amount * this.taxPercentage;
            this.taxAmount = Math.round(100.0d * tax_amount) / 100.0d;
        } else {
            this.taxAmount = 0.0d;
        }
        double tip_amount = Math.round(100.0d * (this.billAmount * this.tipPercentage)) / 100.0d;
        double total_amount = this.billAmount + this.taxAmount + tip_amount;
        this.tipAmount = tip_amount;
        this.totalAmount = total_amount;
        this.totalAmountBeforeRounded = this.totalAmount;
        this.tipAmountBeforeRounded = this.tipAmount;
    }

    public void calculateTip(double percent) {
        setTipPercentage(percent);
        calculateTip();
    }

    public void calculateTip(double percent, double taxPercent) {
        setTaxPercentage(taxPercent);
        calculateTip(percent);
    }

    public void roundUp(boolean roundTip) {
        if (roundTip) {
            this.tipAmount = this.tipAmountBeforeRounded;
            this.tipAmount = Math.ceil(this.tipAmount);
            this.totalAmount = this.billAmount + this.taxAmount + this.tipAmount;
        } else {
            this.totalAmount = this.totalAmountBeforeRounded;
            this.totalAmount = Math.ceil(this.totalAmount);
            this.tipAmount = (this.totalAmount - this.billAmount) - this.taxAmount;
        }
        this.tipPercentage = ((this.totalAmount - this.taxAmount) / this.billAmount) - 1.0d;
    }

    public void roundDown(boolean roundTip) {
        if (roundTip) {
            this.tipAmount = this.tipAmountBeforeRounded;
            this.tipAmount = Math.floor(this.tipAmount);
            this.totalAmount = this.billAmount + this.taxAmount + this.tipAmount;
            this.tipPercentage = ((this.totalAmount - this.taxAmount) / this.billAmount) - 1.0d;
            return;
        }
        if (Math.floor(this.totalAmountBeforeRounded) >= this.billAmount + this.taxAmount) {
            this.totalAmount = this.totalAmountBeforeRounded;
            this.totalAmount = Math.floor(this.totalAmount);
            this.tipAmount = (this.totalAmount - this.billAmount) - this.taxAmount;
            this.tipPercentage = ((this.totalAmount - this.taxAmount) / this.billAmount) - 1.0d;
        }
    }

    public void splitBill(int people) {
        double tax_amount;
        if (people < 1) {
            throw new IllegalArgumentException("Number of people cannot be below one.");
        }
        this.numberOfPeople = people;
        this.splitBillAmount = Math.floor((this.billAmount / this.numberOfPeople) * 100.0d) / 100.0d;
        if (this.taxPercentage > 0.0d) {
            tax_amount = Math.floor((this.taxAmount / this.numberOfPeople) * 100.0d) / 100.0d;
        } else {
            tax_amount = 0.0d;
        }
        double tip_amount = Math.floor((this.tipAmount / this.numberOfPeople) * 100.0d) / 100.0d;
        double total_amount = this.splitBillAmount + tax_amount + tip_amount;
        double adjustment = 0.0d;
        if (total_amount < Math.ceil((this.totalAmount / this.numberOfPeople) * 100.0d) / 100.0d) {
            adjustment = Math.round(((Math.ceil((this.totalAmount / this.numberOfPeople) * 100.0d) / 100.0d) - total_amount) * 100.0d) / 100.0d;
            total_amount += adjustment;
        }
        this.splitAdjustment = adjustment;
        this.splitTaxAmount = tax_amount;
        this.splitTipAmount = tip_amount;
        this.splittotalAmount = total_amount;
    }
}
