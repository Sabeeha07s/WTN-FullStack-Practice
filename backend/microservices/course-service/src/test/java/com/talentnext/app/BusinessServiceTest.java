package com.talentnext.app;
import org.junit.jupiter.api.Test; import org.junit.jupiter.api.extension.ExtendWith; import org.mockito.*; import org.mockito.junit.jupiter.MockitoExtension; import java.util.*; import static org.mockito.Mockito.*; import static org.junit.jupiter.api.Assertions.*;
 @ExtendWith(MockitoExtension.class) class BusinessServiceTest { @Mock Repository repo; @InjectMocks BusinessService svc;
 @Test void creates(){Course x=new Course();when(repo.save(x)).thenReturn(x);assertSame(x,svc.create(x));verify(repo).save(x);}
 @Test void missing(){when(repo.findById(9L)).thenReturn(Optional.empty());assertThrows(org.springframework.web.server.ResponseStatusException.class,()->svc.get(9));}
 }