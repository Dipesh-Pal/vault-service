package com.pal.dipesh.razorpay.vault.controller;

import com.pal.dipesh.razorpay.common.pojo.PaymentProcessorResponse;
import com.pal.dipesh.razorpay.common.pojo.VaultChargeRequest;
import com.pal.dipesh.razorpay.vault.service.VaultService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/internal/vault")
public class InternalVaultController {

    private final VaultService vaultService;

    @PostMapping("/charge")
    ResponseEntity<PaymentProcessorResponse> charge(@RequestBody VaultChargeRequest request){
        PaymentProcessorResponse response = vaultService.charge(request.token(), request.paymentId(), request.amount(), request.methodDetails());
        return ResponseEntity.ok(response);
    }
}
