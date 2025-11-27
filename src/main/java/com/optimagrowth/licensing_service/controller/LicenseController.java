package com.optimagrowth.licensing_service.controller;

import com.optimagrowth.licensing_service.model.License;
import com.optimagrowth.licensing_service.service.LicenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.TimeoutException;

@RestController
@RequestMapping(value="v1/organization/{organizationId}/license")
public class LicenseController {
    @Autowired
    private final LicenseService licenseService;

    public LicenseController(LicenseService licenseService) {
        this.licenseService = licenseService;
    }
    @RequestMapping(value="/{licenseId}/{clientType}", method = RequestMethod.GET)

//    public License getLicensesWithClient(
//            @PathVariable("organizationId") String organizationId,
//            @PathVariable("licenseId") String licenseId,
//            @PathVariable("clientType") String clientType) {
//        return licenseService.getLicense(organizationId,
//                licenseId,clientType);
//    }
    @GetMapping(value="/{licenseId}")
    public ResponseEntity<License> getLicense(@PathVariable("organizationId") String organizationId, @PathVariable("licenseId") String licenseId) {

        License license = licenseService.getLicense(licenseId,organizationId);
        return ResponseEntity.ok(license);
    }
    @GetMapping("/organization")
    public ResponseEntity <License> getLicenseByOrganization(@PathVariable("organizationId") String organizationId) throws TimeoutException {
        List<License> licenseList = licenseService.getLicensesByOrganization(organizationId);
       return ResponseEntity.ok((License) licenseList);
    }

    @PutMapping
    public ResponseEntity<String> updateLicense(@PathVariable("organizationId") String organizationId, @RequestBody License request) {
        return ResponseEntity.ok(licenseService.updateLicense(request, organizationId));
    }

    @PostMapping("/create")
    public ResponseEntity<String> createLicense(
            @PathVariable("organizationId") String organizationId,
            @RequestBody License request) {
        return ResponseEntity.ok(licenseService.createLicense(request,
                organizationId));
    }

    @DeleteMapping(value="/{licenseId}")
    public ResponseEntity<String> deleteLicense(
            @PathVariable("organizationId") String organizationId,
            @PathVariable("licenseId") String licenseId) {
        return ResponseEntity.ok(licenseService.deleteLicense(licenseId,
                organizationId));
    }
}
