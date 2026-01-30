package AutoController;


import com.stage.myProject.controller.AutoController;


import com.stage.myProject.service.AutoService;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.http.MediaType;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;

import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;


@RunWith(MockitoJUnitRunner.class)
public class AutoControllerTest {

    @InjectMocks
    private AutoController autoController;

    @Mock
    private AutoService autoService;

    private MockMvc mockMvc;

    @Before
    public void setup(){
        mockMvc = MockMvcBuilders.standaloneSetup(autoController).setValidator(new LocalValidatorFactoryBean()).setMessageConverters(new MappingJackson2HttpMessageConverter()).build();
    }

    @Test
    public void whenInvalidInput_thenReturn400_andServiceNotCalled() throws Exception{
        String invalidJson = "{ \"targa\": \"\", \"marca\": \"Bmw\", \"modello\": \"Q3 2.0 Tdi SportBack\", \"dataImmatricolazione\": \"07-07-2024\" }";

        mockMvc.perform(post("/auto/create").contentType(MediaType.APPLICATION_JSON).content(invalidJson)).andExpect(status().isBadRequest());


        verify(autoService, never()).addAuto(any());

    }
}
