package com.example.Costumer.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class UpdateClient_dto {
	
	
		private Integer id;
		
		private String username;
	    
	    private Long telephone;
	    
	    private String email;
	    
	    private String password;
	    
	    private String cni;
	    
	    
	    
	    
	    
	    
	    

		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public String getUsername() {
			return username;
		}

		public void setUsername(String username) {
			this.username = username;
		}

		public Long getTelephone() {
			return telephone;
		}

		public void setTelephone(Long telephone) {
			this.telephone = telephone;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}

		public String getCni() {
			return cni;
		}

		public void setCni(String cni) {
			this.cni = cni;
		}

	    
	    

}
