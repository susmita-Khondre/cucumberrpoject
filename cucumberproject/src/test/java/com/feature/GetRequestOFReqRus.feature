Feature:This feature file contains the test of the Get Method request
Scenario: To verify GET method with valid request specification


Given url 'https://reqres.in/api/users?page=2/'
And header x-api-key:'reqres-free-v1'   
When method get
Then status 200
