package bfhl.service;

import bfhl.dto.BfhlRequest;
import bfhl.dto.BfhlResponse;

public interface BfhlService {
    BfhlResponse processData(BfhlRequest request);
}