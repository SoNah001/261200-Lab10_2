public class XpayToPayDAdapter implements PayD{
    private final Xpay xpay;

    public XpayToPayDAdapter(Xpay xpay){
        this.xpay = xpay;
    }

    @Override
    public long getCreditCardNo(){
        return xpay.getCardCVVNo();
    }

    @Override
    public String getCardOwnerName(){
        return xpay.getCustomerName();
    }

    @Override
    public String getCardExpMonthYear(){
        return xpay.getCardExpMonth() + "/" +
                xpay.getCardExpYear();
    }

    @Override
    public Integer getCVVNo(){
        return xpay.getCardCVVNo().intValue();
    }

    @Override
    public Double getTotalAmount(){
        return xpay.getAmount();
    }

    @Override
    public void setCreditCardNo(long creditCardNo) { //ต้องแปลงค่าเพื่อให้เข้ากับ PayD ได้
        xpay.setCreditCardNo(String.valueOf(creditCardNo));
    }

    @Override
    public void setCardOwnerName(String cardOwnerName) {
        xpay.setCustomerName(cardOwnerName);
    }

    @Override
    public void setCardExpMonthYear(String cardExpMonthYear) { //ต้องแปลงค่าเพื่อให้เข้ากับ PayD ได้
        xpay.setCardExpMonth(cardExpMonthYear.substring(0, 2));
        xpay.setCardExpYear(cardExpMonthYear.substring(2, 4));
    }

    @Override
    public void setCVVNo(Integer cVVNo) { //ต้องแปลงค่าเพื่อให้เข้ากับ PayD ได้
        xpay.setCardCVVNo(cVVNo.shortValue());
    }

    @Override
    public void setTotalAmount(Double totalAmount) {
        xpay.setAmount(totalAmount);
    }
}
