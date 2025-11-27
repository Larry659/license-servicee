package com.optimagrowth.licensing_service.service;

import com.optimagrowth.licensing_service.dto.Organization;
import com.optimagrowth.licensing_service.model.License;
import com.optimagrowth.licensing_service.repository.LicenseRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.TimeoutException;


@Service
public class LicenseService {

    private static final Logger logger = LoggerFactory.getLogger(LicenseService.class);


    @Autowired
    MessageSource messages;



    @Autowired
    private LicenseRepository licenseRepository;
            //retrieveOrganizationInfo();
            private void sleep(){
                // Sleeps for 5000 ms (5s) andthen throws a TimeoutException
                try {
                    Thread.sleep(5000);
                    throw new TimeoutException();
                } catch (InterruptedException | TimeoutException e) {
                    logger.error(e.getMessage());
                }
            }

            private void randomlyRunLong(){
                Random rand = new Random();
                int randomNum = rand.nextInt(3) + 1;
                if (randomNum==3)
                    sleep();
            }

    @CircuitBreaker(name = "licenseService",fallbackMethod= "buildFallbackLicenseList")
    public List<License> getLicensesByOrganization(String organizationId)throws TimeoutException {
        randomlyRunLong();
        return licenseRepository.findByOrganizationId(organizationId);
    }

    private List<License> buildFallbackLicenseList(String organizationId,Throwable t){
        List<License> fallbackList = new ArrayList<>();
        License license = new License();
        license.setLicenseId("0000000-00-00000");
        license.setOrganizationId(organizationId);
        license.setProductName(
                "Sorry no licensing information currently available");
        fallbackList.add(license);
        return fallbackList;
    }

//    public License getLicense(String licenseId, String organizationId, String
//            clientType){
//        License license = licenseRepository.findByOrganizationIdAndLicenseId
//                (organizationId, licenseId);
//        if (null == license) {
//            throw new IllegalArgumentException(String.format(
//                    messages.getMessage("license.search.error.message", null, null),
//                    licenseId, organizationId));
//        }
//        Organization organization = retrieveOrganizationInfo(organizationId,
//                clientType);
//        if (null != organization) {
//            license.setOrganizationName(organization.getName());
//            license.setContactName(organization.getContactName());
//            license.setContactEmail(organization.getContactEmail());
//            license.setContactPhone(organization.getContactPhone());
//        }
//        return license.withComment(config.getExampleProperty());
//    }



    public License getLicense(String licenseId, String organizationId){
        License license = licenseRepository
                .findByOrganizationIdAndLicenseId(organizationId, licenseId);
        if (null == license) {
            throw new IllegalArgumentException(
                    String.format(messages.getMessage(
                                    "license.search.error.message", null, null),
                            licenseId, organizationId));
        }
        return license.withComment("License fetched");
    }

    public String createLicense(License license,String organizationId){
        license.setLicenseId(UUID.randomUUID().toString());
        license.setOrganizationId(organizationId);
        licenseRepository.save(license);
        return ("license created");
    }

    public String updateLicense(License license, String organizationId){
        licenseRepository.save(license);
        return ("license updated");
    }


    public String deleteLicense(String licenseId, String organizationId){
        String responseMessage = null;
        License license = new License();
        license.setLicenseId(licenseId);
        licenseRepository.delete(license);
        responseMessage = String.format(messages.getMessage(
                "license.delete.message", null, null),licenseId);
        return responseMessage;
    }
}
