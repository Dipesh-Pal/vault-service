package com.pal.dipesh.razorpay.vault.processor;

import com.pal.dipesh.razorpay.common.util.RandomizerUtil;
import com.pal.dipesh.razorpay.common.pojo.PaymentProcessorRequest;
import com.pal.dipesh.razorpay.common.pojo.PaymentProcessorResponse;

import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;

@Slf4j
@Component
public class CardPaymentProcessor {

    public static final String PAN_CARD_DECLINED = "400000000000002";
    public static final String PAN_CARD_EXPIRED = "400000000000069";

    public PaymentProcessorResponse charge(PaymentProcessorRequest request) {
        // Call Third Party
        String pan = request.pan();

        if(PAN_CARD_DECLINED.equals(pan)) {
            log.warn("Card declined for paymentId: {}, pan: {}", request.paymentId(), pan);
            return new PaymentProcessorResponse.Failure("CARD_DECLINED", "Card was declined by the bank");
        }

        if(PAN_CARD_EXPIRED.equals(pan)) {
            log.warn("Card expired for paymentId: {}, pan: {}", request.paymentId(), pan);
            return new PaymentProcessorResponse.Failure("CARD_EXPIRED", "Card has expired");
        }

        String processorRef = "CARD_PROCESSOR_" + RandomizerUtil.randomBase64(16);

        return new PaymentProcessorResponse.Pending(processorRef);
    }
}