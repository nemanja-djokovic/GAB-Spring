package com.example.ucenje.ucenje.controller;
import com.example.ucenje.ucenje.DTO.HTTPResponse.ApiResponse;
import com.example.ucenje.ucenje.DTO.RealEstateDTO;
import com.example.ucenje.ucenje.model.RealEstate;
import com.example.ucenje.ucenje.service.RealEstateServices;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.params.ParameterizedTest;
import static org.mockito.Mockito.*;


// Cilj UNIT testova je da proverimo kod, e sada cilj je znaci da prpooverimo nas kod, i samim tim da izbacimo ometajuce faktore, tipa bazu, mrezu, fajlove i sl...
// Testiramo samo logiku naseg koda
@ExtendWith(MockitoExtension.class)
public class RealEstateControllerTest {

    // Pravi lazni objekjat, time se obicno ubacuju zavisnosti, servise i sl  vraca samo ono sto mu se kaze, ima isto ime klase i metoda ali nema kod u metodama.?
    @Mock
    RealEstateServices services;

    // Ubacuje pravi element, obicno ide na testiranje pravih controllera, ili onoga sto zelimo u izvornom kodu
    @InjectMocks
    RealEstateController controller;

    @Test
    void getOne_ReturnsWhastServiceReturns(){

        //Pravi lazni objekat
        RealEstate re = mock(RealEstate.class);
        // laziramo i govorimo laznom objektu sta da vrati.
        when(services.getById(38)).thenReturn(re);

        //uzimamo odgovor iz kontrolera
        ResponseEntity<ApiResponse<RealEstate>> result = controller.getOne(38);
        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(re, result.getBody().getData());
    }

    @Test
    void addOne_ReturnSuccess(){
        RealEstateDTO re = mock(RealEstateDTO.class);
        ResponseEntity<ApiResponse<Long>> res = controller.addOne(re);
        //Verify proverava da li mi uopste imamo pozvan servis u controlleru, ako se verify pozove pre controllera ili controller u opste ne zove servis, u verify u kod puca
        verify(services).addRealEstate(re);

        assertEquals(HttpStatus.CREATED, res.getStatusCode());
     }


    @ParameterizedTest
    @ValueSource(ints = {-5, 100, 100000}) // U id polje dostavljamo pratece sadrzaje
    void deleteOne_ReturnSuccess(int id){
        ResponseEntity<Void> res = controller.deleteRealestate(id);
        verify(services).deleteRealEstate(id);
        assertEquals(HttpStatus.NO_CONTENT, res.getStatusCode());
    }
}
