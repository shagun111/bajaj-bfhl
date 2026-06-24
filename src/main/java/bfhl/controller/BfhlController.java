package bfhl.controller;

import bfhl.dto.BfhlRequest;
import bfhl.dto.BfhlResponse;
import bfhl.service.BfhlService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bfhl")
public class BfhlController {

    private final BfhlService bfhlService;

    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }

    @PostMapping
    public ResponseEntity<BfhlResponse> processData(
            @RequestBody BfhlRequest request) {

        return ResponseEntity.ok(
                bfhlService.processData(request)
        );
    }
}